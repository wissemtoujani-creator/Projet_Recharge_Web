<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><c:out value="${titre}"/> - RechargeTN</title>
  <link rel="icon" type="image/svg+xml" href="${ctx}/images/logo.svg">
  <link rel="stylesheet" href="${ctx}/css/style.css">
</head>
<body>
<header>
  <a class="logo" href="${ctx}/"><img src="${ctx}/images/logo.svg" alt=""><span>Recharge<b>TN</b></span></a>
  <nav>
    <c:choose>
      <c:when test="${not empty sessionScope.client}">
        <a href="${ctx}/reservation">Mes réservations</a>
        <a href="${ctx}/reservation?action=nouvelle">Réserver</a>
      </c:when>
      <c:when test="${not empty sessionScope.responsable}">
        <a href="${ctx}/admin">Réservations</a>
        <a href="${ctx}/admin?page=bornes">Bornes et catégories</a>
      </c:when>
      <c:otherwise>
        <a href="${ctx}/connexion">Connexion</a>
        <a href="${ctx}/vehicule">Inscription</a>
      </c:otherwise>
    </c:choose>
  </nav>
  <c:if test="${not empty sessionScope.client or not empty sessionScope.responsable}">
    <form method="POST" action="${ctx}/connexion">
      <span><c:out value="${not empty sessionScope.client ? sessionScope.client.proprietaire : 'Responsable'}"/></span>
      <button type="submit" name="action" value="deconnexion" class="secondaire">Déconnexion</button>
    </form>
  </c:if>
</header>
<main class="${accueil ? 'accueil' : ''}">
<c:if test="${not accueil}"><h1><c:out value="${titre}"/></h1></c:if>
<c:if test="${not empty sessionScope.message}">
  <p class="message"><c:out value="${sessionScope.message}"/></p>
  <c:remove var="message" scope="session"/>
</c:if>
<c:if test="${not empty erreur}">
  <p class="erreur"><c:out value="${erreur}"/></p>
</c:if>
