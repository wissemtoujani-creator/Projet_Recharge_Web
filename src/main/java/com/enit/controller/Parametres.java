package com.enit.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import com.enit.service.MetierException;

import jakarta.servlet.http.HttpServletRequest;

/** Lecture et conversion des parametres des formulaires. */
final class Parametres {

	private Parametres() {
	}

	static String texte(HttpServletRequest request, String nom) {
		String valeur = request.getParameter(nom);
		return valeur == null ? "" : valeur.trim();
	}

	static Integer entier(HttpServletRequest request, String nom) throws MetierException {
		try {
			return Integer.valueOf(texte(request, nom));
		} catch (NumberFormatException e) {
			throw new MetierException("La valeur du champ « " + nom + " » doit être un entier.");
		}
	}

	static BigDecimal decimal(HttpServletRequest request, String nom) throws MetierException {
		try {
			return new BigDecimal(texte(request, nom).replace(',', '.'));
		} catch (NumberFormatException e) {
			throw new MetierException("La valeur du champ « " + nom + " » doit être un nombre.");
		}
	}

	static LocalDateTime date(HttpServletRequest request, String nom) throws MetierException {
		try {
			return LocalDateTime.parse(texte(request, nom));
		} catch (DateTimeParseException e) {
			throw new MetierException("La date de " + (nom.equals("debut") ? "début" : nom) + " est invalide.");
		}
	}
}
