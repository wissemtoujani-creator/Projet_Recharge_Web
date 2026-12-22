package com.enit.service;

import java.math.BigDecimal;
import java.util.List;

import com.enit.entities.Categorie;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class LocalCategorieImpl implements ILocalCategorie {

	@PersistenceContext(unitName = "UP_RECHARGE")
	EntityManager em;

	@Override
	public void ajoutCategorie(Categorie categorie) throws MetierException {
		if (!TYPES.contains(categorie.getType())) {
			throw new MetierException("Le type de catégorie est invalide.");
		}
		if (!PUISSANCES.contains(categorie.getPuissance())) {
			throw new MetierException("La puissance doit être 22, 50, 150 ou 250 kW.");
		}
		verifierPrix(categorie.getPrixKwh());
		em.persist(categorie);
	}

	@Override
	public void modifierPrix(Integer num, BigDecimal prixKwh) throws MetierException {
		verifierPrix(prixKwh);
		Categorie categorie = em.find(Categorie.class, num);
		if (categorie == null) {
			throw new MetierException("Cette catégorie n'existe pas.");
		}
		categorie.setPrixKwh(prixKwh);
	}

	@Override
	public List<Categorie> toutesLesCategories() {
		return em.createQuery("select c from Categorie c order by c.num", Categorie.class).getResultList();
	}

	/** DECIMAL(4,3) : de 0.001 a 9.999, avec 3 decimales au plus. */
	private void verifierPrix(BigDecimal prix) throws MetierException {
		if (prix == null || prix.signum() <= 0 || prix.compareTo(new BigDecimal("9.999")) > 0
				|| prix.stripTrailingZeros().scale() > 3) {
			throw new MetierException("Le prix doit être compris entre 0.001 et 9.999 (3 décimales maximum).");
		}
	}
}
