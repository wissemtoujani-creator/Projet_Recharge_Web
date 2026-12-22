package com.enit.service;

import com.enit.entities.Vehicule;

import jakarta.ejb.Local;

@Local
public interface ILocalVehicule {

	public void ajoutVehicule(Vehicule vehicule) throws MetierException;

	/** Retourne le vehicule si l'immatriculation et le proprietaire correspondent, sinon null. */
	public Vehicule identifier(String immat, String proprietaire);
}
