package com.enit.controller;

import java.io.IOException;

import com.enit.entities.Vehicule;
import com.enit.service.ILocalVehicule;
import com.enit.service.MetierException;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Ajout d'un vehicule : le proprietaire est ensuite connecte automatiquement. */
@WebServlet(name = "vehicule", urlPatterns = { "/vehicule" })
public class VehiculeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@EJB
	private ILocalVehicule metierVehicule;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		getServletContext().getRequestDispatcher("/WEB-INF/vues/ajoutVehicule.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			Vehicule vehicule = new Vehicule(Parametres.texte(request, "immat").toUpperCase(),
					Parametres.texte(request, "proprietaire"), Parametres.texte(request, "marque"),
					Parametres.entier(request, "capacite"));
			metierVehicule.ajoutVehicule(vehicule);

			HttpSession session = ConnexionServlet.ouvrirSession(request);
			session.setAttribute("client", vehicule);
			session.setAttribute("message", "Votre véhicule a été ajouté.");
			response.sendRedirect("reservation");
		} catch (MetierException e) {
			request.setAttribute("erreur", e.getMessage());
			doGet(request, response);
		}
	}
}
