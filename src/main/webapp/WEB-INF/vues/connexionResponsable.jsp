<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Accès responsable"/>
<%@ include file="entete.jsp" %>
<section class="etroit">
  <form method="POST" action="connexion?role=responsable">
    <label>Identifiant
      <input type="text" name="login" value="<c:out value='${param.login}'/>" required></label>
    <label>Mot de passe
      <input type="password" name="motDePasse" required></label>
    <button type="submit" name="action" value="responsable">Se connecter</button>
  </form>
</section>
<%@ include file="pied.jsp" %>
