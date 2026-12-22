<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Modifier la réservation"/>
<%@ include file="entete.jsp" %>
<p>Réservation actuelle : borne <c:out value="${reservation.borne.idBorne}"/>,
  du <c:out value="${reservation.debutAffiche}"/> au <c:out value="${reservation.finAffichee}"/></p>
<c:set var="borneChoisie" value="${empty param.idBorne ? reservation.borne.idBorne : param.idBorne}"/>
<section class="etroit">
  <form method="POST" action="reservation">
    <input type="hidden" name="id" value="${reservation.idReservation}">
    <label>Début
      <input type="datetime-local" name="debut" value="<c:out value='${empty param.debut ? reservation.dateheuredebut : param.debut}'/>" required></label>
    <label>Fin
      <input type="datetime-local" name="fin" value="<c:out value='${empty param.fin ? reservation.dateheurefin : param.fin}'/>" required></label>
    <label>Borne
      <select name="idBorne">
        <c:forEach var="b" items="${listeBornes}">
          <option value="<c:out value='${b.idBorne}'/>" ${b.idBorne == borneChoisie ? 'selected' : ''}>
            <c:out value="${b.idBorne} - ${b.categorie.type}, ${b.categorie.puissance} kW"/>
          </option>
        </c:forEach>
      </select></label>
    <button type="submit" name="action" value="modifier">Enregistrer</button>
    <a href="reservation">Retour</a>
  </form>
</section>
<%@ include file="pied.jsp" %>
