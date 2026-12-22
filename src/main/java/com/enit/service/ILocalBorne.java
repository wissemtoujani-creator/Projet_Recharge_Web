package com.enit.service;

import java.time.LocalDateTime;
import java.util.List;

import com.enit.entities.Borne;

import jakarta.ejb.Local;

@Local
public interface ILocalBorne {

	public static final String FONCTIONNEL = "Fonctionnel";
	public static final List<String> ETATS = List.of(FONCTIONNEL, "Maintenance", "Panne");

	public void ajoutBorne(String idBorne, String etat, Integer numCategorie) throws MetierException;

	public void changerEtat(String idBorne, String etat) throws MetierException;

	public List<Borne> toutesLesBornes();

	public List<Borne> bornesFonctionnelles();

	/** Bornes fonctionnelles sans reservation sur le creneau demande. */
	public List<Borne> bornesDisponibles(LocalDateTime debut, LocalDateTime fin);
}
