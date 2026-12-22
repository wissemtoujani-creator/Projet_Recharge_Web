package com.enit.service;

import jakarta.ejb.ApplicationException;

/** Regle metier non respectee : le message est affiche a l'utilisateur et la transaction est annulee. */
@ApplicationException(rollback = true)
public class MetierException extends Exception {

	private static final long serialVersionUID = 1L;

	public MetierException(String message) {
		super(message);
	}
}
