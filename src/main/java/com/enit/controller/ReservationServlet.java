package com.enit.controller;

import java.io.IOException;
import java.time.LocalDateTime;

import com.enit.entities.Vehicule;
import com.enit.service.ILocalBorne;
import com.enit.service.ILocalReservation;
import com.enit.service.MetierException;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Espace client : consulter, creer et modifier ses reservations. */
@WebServlet(name = "reservation", urlPatterns = { "/reservation" })
public class ReservationServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@EJB
	private ILocalReservation metierReservation;
	@EJB
	private ILocalBorne metierBorne;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = Parametres.texte(request, "action");
		String immat = client(request).getImmat();

		try {
			if (action.equals("nouvelle")) {
				afficher("reserver.jsp", request, response);
				return;
			}
			if (action.equals("rechercher")) {
				chercherBornes(request);
				afficher("reserver.jsp", request, response);
				return;
			}
			if (action.equals("modifier")) {
				afficherModification(request, response, immat);
				return;
			}
		} catch (MetierException e) {
			request.setAttribute("erreur", e.getMessage());
			if (action.equals("rechercher")) {
				afficher("reserver.jsp", request, response);
				return;
			}
		}
		request.setAttribute("listeReservations", metierReservation.reservationsDuVehicule(immat));
		afficher("mesReservations.jsp", request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = Parametres.texte(request, "action");
		String immat = client(request).getImmat();

		try {
			if (action.equals("reserver")) {
				metierReservation.reserver(immat, Parametres.texte(request, "idBorne"),
						Parametres.date(request, "debut"), Parametres.date(request, "fin"));
				request.getSession().setAttribute("message", "Votre réservation est enregistrée.");
			} else if (action.equals("modifier")) {
				metierReservation.modifier(Parametres.entier(request, "id"), immat,
						Parametres.texte(request, "idBorne"), Parametres.date(request, "debut"),
						Parametres.date(request, "fin"));
				request.getSession().setAttribute("message", "Votre réservation a été modifiée.");
			}
			response.sendRedirect("reservation");
		} catch (MetierException e) {
			request.setAttribute("erreur", e.getMessage());
			try {
				if (action.equals("modifier")) {
					afficherModification(request, response, immat);
					return;
				}
				chercherBornes(request);
			} catch (MetierException e2) {
				// Le premier message d'erreur est deja affiche.
				if (action.equals("modifier")) {
					request.setAttribute("listeReservations", metierReservation.reservationsDuVehicule(immat));
					afficher("mesReservations.jsp", request, response);
					return;
				}
			}
			afficher("reserver.jsp", request, response);
		}
	}

	private void chercherBornes(HttpServletRequest request) throws MetierException {
		LocalDateTime debut = Parametres.date(request, "debut");
		LocalDateTime fin = Parametres.date(request, "fin");
		metierReservation.verifierCreneau(debut, fin);
		request.setAttribute("listeBornes", metierBorne.bornesDisponibles(debut, fin));
	}

	private void afficherModification(HttpServletRequest request, HttpServletResponse response, String immat)
			throws MetierException, ServletException, IOException {
		request.setAttribute("reservation",
				metierReservation.chercherModifiable(Parametres.entier(request, "id"), immat));
		request.setAttribute("listeBornes", metierBorne.bornesFonctionnelles());
		afficher("modifierReservation.jsp", request, response);
	}

	private Vehicule client(HttpServletRequest request) {
		return (Vehicule) request.getSession().getAttribute("client");
	}

	private void afficher(String vue, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		getServletContext().getRequestDispatcher("/WEB-INF/vues/" + vue).forward(request, response);
	}
}
