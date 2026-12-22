package com.enit.service;

import java.time.LocalDateTime;
import java.util.List;

import com.enit.entities.Reservation;

import jakarta.ejb.Local;

@Local
public interface ILocalReservation {

	public void verifierCreneau(LocalDateTime debut, LocalDateTime fin) throws MetierException;

	public void reserver(String immat, String idBorne, LocalDateTime debut, LocalDateTime fin) throws MetierException;

	/** Modifie une reservation a venir appartenant au vehicule indique. */
	public void modifier(Integer idReservation, String immat, String idBorne, LocalDateTime debut, LocalDateTime fin)
			throws MetierException;

	/** Retourne la reservation si elle appartient au vehicule et n'a pas commence. */
	public Reservation chercherModifiable(Integer idReservation, String immat) throws MetierException;

	public List<Reservation> reservationsDuVehicule(String immat);

	/**
	 * Toutes les reservations, filtrees par borne, statut (avenir, encours, terminee, averifier) et proprietaire ou
	 * immatriculation. Un filtre vide est ignore.
	 */
	public List<Reservation> rechercher(String idBorne, String statut, String texte);

	/** Nombre de reservations ayant le statut donne (memes valeurs que rechercher). */
	public long compter(String statut);

	/** Annulation par le responsable. */
	public void annuler(Integer idReservation) throws MetierException;
}
