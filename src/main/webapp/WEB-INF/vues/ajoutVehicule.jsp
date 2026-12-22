<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Inscription : ajouter mon véhicule"/>
<%@ include file="entete.jsp" %>
<p>Enregistrez votre véhicule pour réserver une borne. Votre nom et votre immatriculation vous serviront ensuite à vous connecter.
  Un seul véhicule est autorisé par propriétaire.</p>
<section class="etroit">
  <form method="POST" action="vehicule">
    <label>Immatriculation
      <input type="text" name="immat" maxlength="10" placeholder="200TUN1234" value="<c:out value='${param.immat}'/>" required></label>
    <label>Nom et prénom du propriétaire
      <input type="text" name="proprietaire" maxlength="20" value="<c:out value='${param.proprietaire}'/>" required></label>
    <label>Marque
      <input type="text" name="marque" maxlength="15" value="<c:out value='${param.marque}'/>" required></label>
    <label>Capacité de recharge (kW)
      <input type="number" name="capacite" min="1" value="<c:out value='${param.capacite}'/>" required></label>
    <button type="submit">Ajouter mon véhicule</button>
  </form>
  <p>Déjà enregistré ? <a href="connexion">Se connecter</a></p>
</section>
<%@ include file="pied.jsp" %>
