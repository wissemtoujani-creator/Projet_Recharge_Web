<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Toutes les réservations"/>
<%@ include file="entete.jsp" %>
<div class="chiffres">
  <a class="chiffre" href="admin?statut=avenir"><span>À venir</span><strong>${nbAVenir}</strong></a>
  <a class="chiffre" href="admin?statut=encours"><span>En cours</span><strong>${nbEnCours}</strong></a>
  <a class="chiffre ${nbAVerifier > 0 ? 'attention' : ''}" href="admin?statut=averifier"><span>À vérifier</span><strong>${nbAVerifier}</strong></a>
  <a class="chiffre" href="admin?page=bornes"><span>Bornes en service</span><strong>${nbBornesEnService} / ${listeBornes.size()}</strong></a>
</div>
<c:if test="${nbAVerifier > 0}">
  <p class="alerte">
    <strong>À vérifier : ${nbAVerifier}</strong> réservation(s) à venir ou en cours sur une borne en panne ou en maintenance.
    <a href="admin?statut=averifier">Afficher</a>
  </p>
</c:if>
<section>
  <form method="GET" action="admin" class="ligne">
    <label>Borne
      <select name="borne">
        <option value="">Toutes</option>
        <c:forEach var="b" items="${listeBornes}">
          <option ${b.idBorne == param.borne ? 'selected' : ''}><c:out value="${b.idBorne}"/></option>
        </c:forEach>
      </select></label>
    <label>Statut
      <select name="statut">
        <option value="">Tous</option>
        <option value="avenir" ${param.statut == 'avenir' ? 'selected' : ''}>À venir</option>
        <option value="encours" ${param.statut == 'encours' ? 'selected' : ''}>En cours</option>
        <option value="terminee" ${param.statut == 'terminee' ? 'selected' : ''}>Terminée</option>
        <option value="averifier" ${param.statut == 'averifier' ? 'selected' : ''}>À vérifier</option>
      </select></label>
    <label>Propriétaire ou immatriculation
      <input type="text" name="recherche" maxlength="20" value="<c:out value='${param.recherche}'/>"></label>
    <button type="submit">Filtrer</button>
    <a href="admin">Effacer les filtres</a>
  </form>
</section>
<c:set var="filtres" value="${pageContext.request.queryString}"/>
<c:choose>
  <c:when test="${empty listeReservations}"><p>Aucune réservation à afficher.</p></c:when>
  <c:otherwise>
    <div class="tableau"><table>
      <tr><th>N°</th><th>Propriétaire</th><th>Véhicule</th><th>Borne</th><th>État de la borne</th><th>Début</th><th>Fin</th><th>Statut</th><th></th></tr>
      <c:forEach var="r" items="${listeReservations}">
        <tr class="${r.AVerifier ? 'a-verifier' : ''}">
          <td>${r.idReservation}</td>
          <td><c:out value="${r.vehicule.proprietaire}"/></td>
          <td><c:out value="${r.vehicule.marque}"/> (<c:out value="${r.vehicule.immat}"/>)</td>
          <td><c:out value="${r.borne.idBorne}"/></td>
          <td><span class="pastille ${r.borne.etat == 'Fonctionnel' ? 'ok' : r.borne.etat == 'Panne' ? 'ko' : 'attention'}"><c:out value="${r.borne.etat}"/></span></td>
          <td><c:out value="${r.debutAffiche}"/></td>
          <td><c:out value="${r.finAffichee}"/></td>
          <td><span class="pastille ${r.statut == 'À venir' ? 'info' : r.statut == 'En cours' ? 'ok' : ''}"><c:out value="${r.statut}"/></span></td>
          <td><c:if test="${r.statut != 'Terminée'}">
            <form method="POST" action="admin${empty filtres ? '' : '?'}<c:out value='${filtres}'/>" onsubmit="return confirm('Annuler cette réservation ?');">
              <input type="hidden" name="id" value="${r.idReservation}">
              <button type="submit" name="action" value="annuler" class="danger">Annuler</button>
            </form>
          </c:if></td>
        </tr>
      </c:forEach>
    </table></div>
  </c:otherwise>
</c:choose>
<%@ include file="pied.jsp" %>
