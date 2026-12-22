package com.enit.service;

import com.enit.entities.Vehicule;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

@Stateless
public class LocalVehiculeImpl implements ILocalVehicule {

	@PersistenceContext(unitName = "UP_RECHARGE")
	EntityManager em;

	@Override
	public void ajoutVehicule(Vehicule vehicule) throws MetierException {
		verifierTexte(vehicule.getImmat(), 10, "L'immatriculation");
		verifierTexte(vehicule.getProprietaire(), 20, "Le nom du propriétaire");
		verifierTexte(vehicule.getMarque(), 15, "La marque");
		if (vehicule.getCapacite() == null || vehicule.getCapacite() <= 0) {
			throw new MetierException("La capacité doit être un entier positif.");
		}
		if (em.find(Vehicule.class, vehicule.getImmat()) != null) {
			throw new MetierException("Cette immatriculation est déjà enregistrée.");
		}
		Query req = em.createQuery("select count(v) from Vehicule v where lower(v.proprietaire) = lower(:proprietaire)");
		req.setParameter("proprietaire", vehicule.getProprietaire());
		if ((Long) req.getSingleResult() > 0) {
			throw new MetierException("Ce propriétaire a déjà un véhicule enregistré.");
		}
		em.persist(vehicule);
	}

	@Override
	public Vehicule identifier(String immat, String proprietaire) {
		Vehicule vehicule = em.find(Vehicule.class, immat);
		if (vehicule != null && vehicule.getProprietaire().equalsIgnoreCase(proprietaire)) {
			return vehicule;
		}
		return null;
	}

	private void verifierTexte(String valeur, int tailleMax, String champ) throws MetierException {
		if (valeur == null || valeur.isBlank() || valeur.length() > tailleMax) {
			throw new MetierException(champ + " est obligatoire (" + tailleMax + " caractères maximum).");
		}
	}
}
