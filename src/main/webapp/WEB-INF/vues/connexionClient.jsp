<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Connexion"/>
<%@ include file="entete.jsp" %>
<section class="etroit">
  <p>Identifiez-vous avec les informations de votre véhicule enregistré.</p>
  <form method="POST" action="connexion">
    <label>Nom et prénom du propriétaire
      <input type="text" name="proprietaire" maxlength="20" value="<c:out value='${param.proprietaire}'/>" required></label>
    <label>Immatriculation
      <input type="text" name="immat" maxlength="10" value="<c:out value='${param.immat}'/>" required></label>
    <button type="submit" name="action" value="client">Se connecter</button>
  </form>
  <p>Première visite ? <a href="vehicule">Enregistrer mon véhicule</a></p>
</section>
<%@ include file="pied.jsp" %>
