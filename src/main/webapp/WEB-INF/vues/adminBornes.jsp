<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Bornes et catégories"/>
<%@ include file="entete.jsp" %>
<h2>Bornes</h2>
<div class="tableau"><table>
  <tr><th>Borne</th><th>Catégorie</th><th>Puissance</th><th>État</th><th>Changer l'état</th></tr>
  <c:forEach var="b" items="${listeBornes}">
    <tr>
      <td><c:out value="${b.idBorne}"/></td>
      <td><c:out value="${b.categorie.type}"/></td>
      <td><c:out value="${b.categorie.puissance}"/> kW</td>
      <td><span class="pastille ${b.etat == 'Fonctionnel' ? 'ok' : b.etat == 'Panne' ? 'ko' : 'attention'}"><c:out value="${b.etat}"/></span></td>
      <td>
        <form method="POST" action="admin" class="ligne">
          <input type="hidden" name="page" value="bornes">
          <input type="hidden" name="idBorne" value="<c:out value='${b.idBorne}'/>">
          <select name="etat" aria-label="État">
            <c:forEach var="e" items="${etats}"><option ${e == b.etat ? 'selected' : ''}>${e}</option></c:forEach>
          </select>
          <button type="submit" name="action" value="changerEtat">Modifier</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table></div>
<section>
  <h3>Ajouter une borne</h3>
  <form method="POST" action="admin" class="ligne">
    <input type="hidden" name="page" value="bornes">
    <label>Identifiant <input type="text" name="idBorne" minlength="4" maxlength="4" placeholder="B007" required></label>
    <label>Catégorie
      <select name="num">
        <c:forEach var="c" items="${listeCategories}">
          <option value="${c.num}"><c:out value="${c.type}, ${c.puissance} kW"/></option>
        </c:forEach>
      </select></label>
    <label>État
      <select name="etat"><c:forEach var="e" items="${etats}"><option>${e}</option></c:forEach></select></label>
    <button type="submit" name="action" value="ajouterBorne">Ajouter</button>
  </form>
</section>

<h2>Catégories</h2>
<div class="tableau"><table>
  <tr><th>N°</th><th>Type</th><th>Puissance</th><th>Prix/kWh</th></tr>
  <c:forEach var="c" items="${listeCategories}">
    <tr>
      <td>${c.num}</td>
      <td><c:out value="${c.type}"/></td>
      <td>${c.puissance} kW</td>
      <td>
        <form method="POST" action="admin" class="ligne">
          <input type="hidden" name="page" value="bornes">
          <input type="hidden" name="num" value="${c.num}">
          <input type="number" name="prix" step="0.001" min="0.001" max="9.999" value="${c.prixKwh}" aria-label="Prix" required>
          <button type="submit" name="action" value="modifierPrix">Modifier</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table></div>
<section>
  <h3>Ajouter une catégorie</h3>
  <form method="POST" action="admin" class="ligne">
    <input type="hidden" name="page" value="bornes">
    <label>Type
      <select name="type"><c:forEach var="t" items="${types}"><option>${t}</option></c:forEach></select></label>
    <label>Puissance (kW)
      <select name="puissance"><c:forEach var="p" items="${puissances}"><option>${p}</option></c:forEach></select></label>
    <label>Prix/kWh <input type="number" name="prix" step="0.001" min="0.001" max="9.999" required></label>
    <button type="submit" name="action" value="ajouterCategorie">Ajouter</button>
  </form>
</section>
<%@ include file="pied.jsp" %>
