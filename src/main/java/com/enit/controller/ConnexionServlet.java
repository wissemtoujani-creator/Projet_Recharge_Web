package com.enit.controller;

import java.io.IOException;

import com.enit.entities.Vehicule;
import com.enit.service.ILocalVehicule;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/** Connexion du client (proprietaire + immatriculation) et du responsable (compte defini dans web.xml). */
@WebServlet(name = "connexion", urlPatterns = { "/connexion" })
public class ConnexionServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@EJB
	private ILocalVehicule metierVehicule;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String vue = Parametres.texte(request, "role").equals("responsable") ? "connexionResponsable.jsp"
				: "connexionClient.jsp";
		getServletContext().getRequestDispatcher("/WEB-INF/vues/" + vue).forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = Parametres.texte(request, "action");

		if (action.equals("client")) {
			String immat = Parametres.texte(request, "immat").toUpperCase();
			Vehicule vehicule = metierVehicule.identifier(immat, Parametres.texte(request, "proprietaire"));
			if (vehicule != null) {
				ouvrirSession(request).setAttribute("client", vehicule);
				response.sendRedirect("reservation");
				return;
			}
			request.setAttribute("erreur", "Aucun véhicule ne correspond à ce propriétaire et à cette immatriculation.");
		} else if (action.equals("responsable")) {
			String login = getServletContext().getInitParameter("responsableLogin");
			String motDePasse = getServletContext().getInitParameter("responsableMotDePasse");
			if (login.equals(request.getParameter("login")) && motDePasse.equals(request.getParameter("motDePasse"))) {
				ouvrirSession(request).setAttribute("responsable", login);
				response.sendRedirect("admin");
				return;
			}
			request.setAttribute("erreur", "Identifiant ou mot de passe incorrect.");
		} else if (action.equals("deconnexion")) {
			request.getSession().invalidate();
			response.sendRedirect("index.jsp");
			return;
		}
		doGet(request, response);
	}

	/** Demarre une nouvelle session pour ne pas melanger les roles client et responsable. */
	static HttpSession ouvrirSession(HttpServletRequest request) {
		request.getSession().invalidate();
		return request.getSession(true);
	}
}
