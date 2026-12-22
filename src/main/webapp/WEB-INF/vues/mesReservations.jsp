<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Mes réservations"/>
<%@ include file="entete.jsp" %>
<p>Véhicule : <c:out value="${sessionScope.client.marque}"/>, <c:out value="${sessionScope.client.immat}"/>,
  <c:out value="${sessionScope.client.capacite}"/> kW</p>
<c:choose>
  <c:when test="${empty listeReservations}">
    <section class="vide">
      <img src="${ctx}/images/calendrier.svg" alt="">
      <p>Vous n'avez aucune réservation.</p>
      <a class="bouton" href="reservation?action=nouvelle">Réserver une borne</a>
    </section>
  </c:when>
  <c:otherwise>
    <div class="tableau"><table>
      <tr><th>Borne</th><th>Type</th><th>Puissance</th><th>Prix/kWh</th><th>Début</th><th>Fin</th><th>Statut</th><th></th></tr>
      <c:forEach var="r" items="${listeReservations}">
        <tr>
          <td><c:out value="${r.borne.idBorne}"/></td>
          <td><c:out value="${r.borne.categorie.type}"/></td>
          <td><c:out value="${r.borne.categorie.puissance}"/> kW</td>
          <td><c:out value="${r.borne.categorie.prixKwh}"/></td>
          <td><c:out value="${r.debutAffiche}"/></td>
          <td><c:out value="${r.finAffichee}"/></td>
          <td><span class="pastille ${r.statut == 'À venir' ? 'info' : r.statut == 'En cours' ? 'ok' : ''}"><c:out value="${r.statut}"/></span></td>
          <td><c:if test="${r.statut == 'À venir'}">
            <a href="reservation?action=modifier&amp;id=${r.idReservation}">Modifier</a>
          </c:if></td>
        </tr>
      </c:forEach>
    </table></div>
  </c:otherwise>
</c:choose>
<%@ include file="pied.jsp" %>
