<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bus Travel Peru</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/recursos/css/header.css">
<c:if test="${not empty param.estiloPagina}">
	<link rel="stylesheet"
		href="${pageContext.request.contextPath}/recursos/css/${param.estiloPagina}">
</c:if>
</head>
<body>
	<nav class="navbar navbar-expand-lg navbar-light bg-light">
		<div class="container">
			<a class="navbar-brand fw-bold"
				href="${pageContext.request.contextPath}/inicio"> <img
				alt="TravelBusPeru"
				src="${pageContext.request.contextPath}/recursos/img/logo.png"
				class="logo-header">
			</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="nav nav-pills ms-auto">
					<li class="nav-item"><a class="nav-link active"
						href="inicio">Inicio</a></li>

				</ul>
			</div>
		</div>
	</nav>