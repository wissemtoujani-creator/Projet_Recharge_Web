<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Rechargez votre véhicule sans attendre"/>
<c:set var="accueil" value="true"/>
<%@ include file="WEB-INF/vues/entete.jsp" %>
<div class="hero">
  <div class="hero-contenu">
    <div>
      <h1><c:out value="${titre}"/></h1>
      <p>Choisissez un créneau, consultez les bornes disponibles et réservez votre recharge à l'avance.</p>
      <div class="actions">
        <c:choose>
          <c:when test="${not empty sessionScope.client}">
            <a class="bouton" href="reservation?action=nouvelle">Réserver une borne</a>
            <a class="bouton contour" href="reservation">Voir mes réservations</a>
          </c:when>
          <c:when test="${not empty sessionScope.responsable}">
            <a class="bouton" href="admin">Gérer les réservations</a>
          </c:when>
          <c:otherwise>
            <a class="bouton" href="connexion">J'ai déjà un véhicule enregistré</a>
            <a class="bouton contour" href="vehicule">Première visite</a>
          </c:otherwise>
        </c:choose>
      </div>
    </div>
    <img src="${ctx}/images/hero.svg" alt="Voiture électrique branchée à une borne de recharge">
  </div>
</div>
<div class="etapes">
  <h2>Comment ça marche</h2>
  <ol>
    <li><img src="${ctx}/images/voiture.svg" alt="">
      <h3>1. Ajoutez votre véhicule</h3>
      <p>Immatriculation, nom, marque et capacité de recharge.</p></li>
    <li><img src="${ctx}/images/calendrier.svg" alt="">
      <h3>2. Choisissez un créneau</h3>
      <p>Seules les bornes libres et en service vous sont proposées.</p></li>
    <li><img src="${ctx}/images/borne.svg" alt="">
      <h3>3. Rechargez</h3>
      <p>La borne vous est réservée. Un imprévu ? Changez la date en ligne.</p></li>
  </ol>
  <c:if test="${empty sessionScope.client and empty sessionScope.responsable}">
    <p class="discret"><a href="connexion?role=responsable">Accès responsable de la station</a></p>
  </c:if>
</div>
<%@ include file="WEB-INF/vues/pied.jsp" %>
