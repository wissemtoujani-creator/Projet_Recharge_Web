package com.enit.controller;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Reserve /reservation au client connecte et /admin au responsable. */
@WebFilter(filterName = "acces", urlPatterns = { "/reservation", "/admin" })
public class AccesFilter extends HttpFilter {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		String role = request.getServletPath().equals("/admin") ? "responsable" : "client";
		if (request.getSession().getAttribute(role) == null) {
			response.sendRedirect(role.equals("responsable") ? "connexion?role=responsable" : "connexion");
			return;
		}
		chain.doFilter(request, response);
	}
}
