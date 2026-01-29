<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error en la Compra</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5 text-center">
        <h1 class="text-danger">¡Ups! Algo salió mal</h1>
        
        <div class="alert alert-danger mt-4">
            <%= request.getAttribute("mensajeError") != null ? request.getAttribute("mensajeError") : "Error desconocido" %>
        </div>

        <a href="inicio" class="btn btn-primary mt-3">Volver al Inicio</a>
    </div>
</body>
</html>