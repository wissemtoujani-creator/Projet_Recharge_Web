package com.enit.controller;

import java.io.IOException;

import com.enit.entities.Categorie;
import com.enit.service.ILocalBorne;
import com.enit.service.ILocalCategorie;
import com.enit.service.ILocalReservation;
import com.enit.service.MetierException;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Espace responsable : reservations, bornes et categories. */
@WebServlet(name = "admin", urlPatterns = { "/admin" })
public class AdminServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@EJB
	private ILocalReservation metierReservation;
	@EJB
	private ILocalBorne metierBorne;
	@EJB
	private ILocalCategorie metierCategorie;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String vue;
		if (Parametres.texte(request, "page").equals("bornes")) {
			request.setAttribute("listeBornes", metierBorne.toutesLesBornes());
			request.setAttribute("listeCategories", metierCategorie.toutesLesCategories());
			request.setAttribute("etats", ILocalBorne.ETATS);
			request.setAttribute("types", ILocalCategorie.TYPES);
			request.setAttribute("puissances", ILocalCategorie.PUISSANCES);
			vue = "adminBornes.jsp";
		} else {
			request.setAttribute("listeReservations", metierReservation.rechercher(
					Parametres.texte(request, "borne"), Parametres.texte(request, "statut"),
					Parametres.texte(request, "recherche")));
			request.setAttribute("nbAVenir", metierReservation.compter("avenir"));
			request.setAttribute("nbEnCours", metierReservation.compter("encours"));
			request.setAttribute("nbAVerifier", metierReservation.compter("averifier"));
			request.setAttribute("nbBornesEnService", metierBorne.bornesFonctionnelles().size());
			request.setAttribute("listeBornes", metierBorne.toutesLesBornes());
			vue = "adminReservations.jsp";
		}
		getServletContext().getRequestDispatcher("/WEB-INF/vues/" + vue).forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = Parametres.texte(request, "action");
		String message = null;

		try {
			if (action.equals("annuler")) {
				metierReservation.annuler(Parametres.entier(request, "id"));
				message = "La réservation a été annulée.";
			} else if (action.equals("ajouterBorne")) {
				metierBorne.ajoutBorne(Parametres.texte(request, "idBorne").toUpperCase(),
						Parametres.texte(request, "etat"), Parametres.entier(request, "num"));
				message = "La borne a été ajoutée.";
			} else if (action.equals("changerEtat")) {
				metierBorne.changerEtat(Parametres.texte(request, "idBorne"), Parametres.texte(request, "etat"));
				message = "L'état de la borne a été modifié.";
			} else if (action.equals("ajouterCategorie")) {
				metierCategorie.ajoutCategorie(new Categorie(Parametres.texte(request, "type"),
						Parametres.entier(request, "puissance"), Parametres.decimal(request, "prix")));
				message = "La catégorie a été ajoutée.";
			} else if (action.equals("modifierPrix")) {
				metierCategorie.modifierPrix(Parametres.entier(request, "num"), Parametres.decimal(request, "prix"));
				message = "Le prix a été modifié.";
			}
			request.getSession().setAttribute("message", message);
			if (Parametres.texte(request, "page").equals("bornes")) {
				response.sendRedirect("admin?page=bornes");
			} else {
				// Les filtres sont dans l'URL : on les garde apres une annulation.
				String filtres = request.getQueryString();
				response.sendRedirect(filtres == null ? "admin" : "admin?" + filtres);
			}
		} catch (MetierException e) {
			request.setAttribute("erreur", e.getMessage());
			doGet(request, response);
		}
	}
}
