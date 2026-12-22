package com.enit.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.enit.entities.Borne;
import com.enit.entities.Reservation;
import com.enit.entities.Vehicule;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@Stateless
public class LocalReservationImpl implements ILocalReservation {

	private static final String A_VERIFIER = "r.dateheurefin > :maintenant and r.borne.etat <> :fonctionnel";

	@PersistenceContext(unitName = "UP_RECHARGE")
	EntityManager em;

	@Override
	public void verifierCreneau(LocalDateTime debut, LocalDateTime fin) throws MetierException {
		if (debut == null || fin == null) {
			throw new MetierException("Les dates de début et de fin sont obligatoires.");
		}
		if (!debut.isAfter(LocalDateTime.now())) {
			throw new MetierException("La date de début doit être dans le futur.");
		}
		if (!fin.isAfter(debut)) {
			throw new MetierException("La date de fin doit être après la date de début.");
		}
	}

	@Override
	public void reserver(String immat, String idBorne, LocalDateTime debut, LocalDateTime fin) throws MetierException {
		verifierCreneau(debut, fin);
		Vehicule vehicule = verrouillerVehicule(immat);
		Borne borne = verrouillerBorne(idBorne);
		verifierDisponibilite(vehicule, borne, debut, fin, 0);
		em.persist(new Reservation(borne, vehicule, debut, fin));
	}

	@Override
	public void modifier(Integer idReservation, String immat, String idBorne, LocalDateTime debut, LocalDateTime fin)
			throws MetierException {
		verifierCreneau(debut, fin);
		Vehicule vehicule = verrouillerVehicule(immat);
		Reservation reservation = chercherModifiable(idReservation, immat);
		Borne borne = verrouillerBorne(idBorne);
		verifierDisponibilite(vehicule, borne, debut, fin, idReservation);
		reservation.setBorne(borne);
		reservation.setDateheuredebut(debut);
		reservation.setDateheurefin(fin);
	}

	@Override
	public Reservation chercherModifiable(Integer idReservation, String immat) throws MetierException {
		Reservation reservation = em.find(Reservation.class, idReservation);
		if (reservation == null || !reservation.getVehicule().getImmat().equals(immat)) {
			throw new MetierException("Cette réservation est introuvable.");
		}
		if (!reservation.getDateheuredebut().isAfter(LocalDateTime.now())) {
			throw new MetierException("Une réservation déjà commencée ne peut plus être modifiée.");
		}
		return reservation;
	}

	@Override
	public List<Reservation> reservationsDuVehicule(String immat) {
		return em.createQuery("select r from Reservation r where r.vehicule.immat = :immat order by r.dateheuredebut desc",
				Reservation.class)
				.setParameter("immat", immat)
				.getResultList();
	}

	@Override
	public List<Reservation> rechercher(String idBorne, String statut, String texte) {
		StringBuilder jpql = new StringBuilder("select r from Reservation r where 1 = 1");
		Map<String, Object> parametres = new HashMap<>();

		if (!idBorne.isEmpty()) {
			jpql.append(" and r.borne.idBorne = :idBorne");
			parametres.put("idBorne", idBorne);
		}
		if (!texte.isEmpty()) {
			jpql.append(" and (locate(:texte, lower(r.vehicule.proprietaire)) > 0"
					+ " or locate(:texte, lower(r.vehicule.immat)) > 0)");
			parametres.put("texte", texte.toLowerCase());
		}
		String condition = conditionStatut(statut);
		if (condition != null) {
			jpql.append(" and ").append(condition);
			parametres.put("maintenant", LocalDateTime.now());
			if (condition.equals(A_VERIFIER)) {
				parametres.put("fonctionnel", ILocalBorne.FONCTIONNEL);
			}
		}
		jpql.append(" order by r.dateheuredebut desc");

		TypedQuery<Reservation> req = em.createQuery(jpql.toString(), Reservation.class);
		parametres.forEach(req::setParameter);
		return req.getResultList();
	}

	@Override
	public long compter(String statut) {
		TypedQuery<Long> req = em.createQuery(
				"select count(r) from Reservation r where " + conditionStatut(statut), Long.class);
		req.setParameter("maintenant", LocalDateTime.now());
		if (statut.equals("averifier")) {
			req.setParameter("fonctionnel", ILocalBorne.FONCTIONNEL);
		}
		return req.getSingleResult();
	}

	private String conditionStatut(String statut) {
		switch (statut) {
		case "avenir":
			return "r.dateheuredebut > :maintenant";
		case "encours":
			return "r.dateheuredebut <= :maintenant and r.dateheurefin > :maintenant";
		case "terminee":
			return "r.dateheurefin <= :maintenant";
		case "averifier":
			return A_VERIFIER;
		default:
			return null;
		}
	}

	@Override
	public void annuler(Integer idReservation) throws MetierException {
		Reservation reservation = em.find(Reservation.class, idReservation);
		if (reservation == null) {
			throw new MetierException("Cette réservation est introuvable.");
		}
		if (!reservation.getDateheurefin().isAfter(LocalDateTime.now())) {
			throw new MetierException("Une réservation terminée ne peut pas être annulée.");
		}
		em.remove(reservation);
	}

	// Les verrous evitent que deux clients reservent la meme borne au meme moment.

	private Vehicule verrouillerVehicule(String immat) throws MetierException {
		Vehicule vehicule = em.find(Vehicule.class, immat, LockModeType.PESSIMISTIC_WRITE);
		if (vehicule == null) {
			throw new MetierException("Ce véhicule n'existe pas.");
		}
		return vehicule;
	}

	private Borne verrouillerBorne(String idBorne) throws MetierException {
		Borne borne = idBorne == null ? null : em.find(Borne.class, idBorne, LockModeType.PESSIMISTIC_WRITE);
		if (borne == null) {
			throw new MetierException("Cette borne n'existe pas.");
		}
		return borne;
	}

	/** idIgnore : reservation en cours de modification, 0 pour une nouvelle reservation. */
	private void verifierDisponibilite(Vehicule vehicule, Borne borne, LocalDateTime debut, LocalDateTime fin,
			Integer idIgnore) throws MetierException {
		if (!ILocalBorne.FONCTIONNEL.equals(borne.getEtat())) {
			throw new MetierException("La borne " + borne.getIdBorne() + " n'est pas en service.");
		}
		if (compterChevauchements("r.borne = :cible", borne, debut, fin, idIgnore) > 0) {
			throw new MetierException("La borne " + borne.getIdBorne() + " est déjà réservée sur ce créneau.");
		}
		if (compterChevauchements("r.vehicule = :cible", vehicule, debut, fin, idIgnore) > 0) {
			throw new MetierException("Votre véhicule a déjà une réservation sur ce créneau.");
		}
	}

	private long compterChevauchements(String condition, Object cible, LocalDateTime debut, LocalDateTime fin,
			Integer idIgnore) {
		Query req = em.createQuery("select count(r) from Reservation r where " + condition
				+ " and r.dateheuredebut < :fin and r.dateheurefin > :debut and r.idReservation <> :idIgnore");
		req.setParameter("cible", cible);
		req.setParameter("debut", debut);
		req.setParameter("fin", fin);
		req.setParameter("idIgnore", idIgnore);
		return (Long) req.getSingleResult();
	}
}
