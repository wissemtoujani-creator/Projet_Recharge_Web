package com.enit.service;

import java.time.LocalDateTime;
import java.util.List;

import com.enit.entities.Borne;
import com.enit.entities.Categorie;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class LocalBorneImpl implements ILocalBorne {

	@PersistenceContext(unitName = "UP_RECHARGE")
	EntityManager em;

	@Override
	public void ajoutBorne(String idBorne, String etat, Integer numCategorie) throws MetierException {
		if (idBorne == null || !idBorne.matches("[A-Z0-9]{4}")) {
			throw new MetierException("L'identifiant doit contenir exactement 4 lettres ou chiffres.");
		}
		verifierEtat(etat);
		if (em.find(Borne.class, idBorne) != null) {
			throw new MetierException("La borne " + idBorne + " existe déjà.");
		}
		Categorie categorie = em.find(Categorie.class, numCategorie);
		if (categorie == null) {
			throw new MetierException("Cette catégorie n'existe pas.");
		}
		em.persist(new Borne(idBorne, etat, categorie));
	}

	@Override
	public void changerEtat(String idBorne, String etat) throws MetierException {
		verifierEtat(etat);
		Borne borne = em.find(Borne.class, idBorne);
		if (borne == null) {
			throw new MetierException("Cette borne n'existe pas.");
		}
		borne.setEtat(etat);
	}

	@Override
	public List<Borne> toutesLesBornes() {
		return em.createQuery("select b from Borne b order by b.idBorne", Borne.class).getResultList();
	}

	@Override
	public List<Borne> bornesFonctionnelles() {
		return em.createQuery("select b from Borne b where b.etat = :etat order by b.idBorne", Borne.class)
				.setParameter("etat", FONCTIONNEL)
				.getResultList();
	}

	@Override
	public List<Borne> bornesDisponibles(LocalDateTime debut, LocalDateTime fin) {
		return em.createQuery("select b from Borne b where b.etat = :etat and not exists ("
				+ "select r.idReservation from Reservation r where r.borne = b "
				+ "and r.dateheuredebut < :fin and r.dateheurefin > :debut) order by b.idBorne", Borne.class)
				.setParameter("etat", FONCTIONNEL)
				.setParameter("debut", debut)
				.setParameter("fin", fin)
				.getResultList();
	}

	private void verifierEtat(String etat) throws MetierException {
		if (etat == null || !ETATS.contains(etat)) {
			throw new MetierException("L'état de la borne est invalide.");
		}
	}
}
