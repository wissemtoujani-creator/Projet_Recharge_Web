<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<c:set var="titre" value="Une erreur est survenue"/>
<%@ include file="entete.jsp" %>
<p>La page demandée est introuvable ou l'opération n'a pas pu aboutir.</p>
<p><a href="${pageContext.request.contextPath}/">Retour à l'accueil</a></p>
<%@ include file="pied.jsp" %>
