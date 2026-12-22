<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Réserver une borne"/>
<%@ include file="entete.jsp" %>
<section>
  <form method="GET" action="reservation" class="ligne">
    <label>Début <input type="datetime-local" name="debut" value="<c:out value='${param.debut}'/>" required></label>
    <label>Fin <input type="datetime-local" name="fin" value="<c:out value='${param.fin}'/>" required></label>
    <button type="submit" name="action" value="rechercher">Voir les bornes disponibles</button>
  </form>
</section>
<c:if test="${listeBornes != null}">
  <h2>Bornes disponibles</h2>
  <c:choose>
    <c:when test="${empty listeBornes}">
      <p>Aucune borne n'est disponible sur ce créneau. Essayez d'autres dates.</p>
    </c:when>
    <c:otherwise>
      <div class="cartes">
        <c:forEach var="b" items="${listeBornes}">
          <article class="carte">
            <div class="carte-titre">
              <img src="${ctx}/images/borne.svg" alt="">
              <div>
                <h3>Borne <c:out value="${b.idBorne}"/></h3>
                <span>Type : <c:out value="${b.categorie.type}"/></span>
              </div>
            </div>
            <p class="puissance">${b.categorie.puissance} <small>kW</small></p>
            <%-- Jauge : puissance par rapport au maximum de 250 kW --%>
            <div class="jauge" title="${b.categorie.puissance} kW sur 250 kW maximum"><span style="width: ${b.categorie.puissance * 100 / 250}%"></span></div>
            <p class="prix">Prix par kWh : <strong><c:out value="${b.categorie.prixKwh}"/></strong></p>
            <form method="POST" action="reservation">
              <input type="hidden" name="idBorne" value="<c:out value='${b.idBorne}'/>">
              <input type="hidden" name="debut" value="<c:out value='${param.debut}'/>">
              <input type="hidden" name="fin" value="<c:out value='${param.fin}'/>">
              <button type="submit" name="action" value="reserver">Réserver</button>
            </form>
          </article>
        </c:forEach>
      </div>
    </c:otherwise>
  </c:choose>
</c:if>
<%@ include file="pied.jsp" %>
