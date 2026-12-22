package com.enit.service;

import java.math.BigDecimal;
import java.util.List;

import com.enit.entities.Categorie;

import jakarta.ejb.Local;

@Local
public interface ILocalCategorie {

	public static final List<String> TYPES = List.of("normale", "rapide", "ultrarapide", "supercharge");
	public static final List<Integer> PUISSANCES = List.of(22, 50, 150, 250);

	public void ajoutCategorie(Categorie categorie) throws MetierException;

	public void modifierPrix(Integer num, BigDecimal prixKwh) throws MetierException;

	public List<Categorie> toutesLesCategories();
}
