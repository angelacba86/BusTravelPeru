<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Acceso Intranet - BusTravel</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<link rel="stylesheet" href="recursos/css/login.css">
</head>
<body>

	<div class="login-container">
		<div class="card login-card">
			<div class="row g-0">

				<div class="col-md-12">
					<div class="card-body p-5">

						<div class="text-center mb-4">
							<img src="recursos/img/logo.png" alt="Logo" height="100">
							<h4 class="mt-3 fw-bold text-primary">Intranet Corporativa</h4>
						</div>

						<c:if test="${not empty mensajeError}">
							<div class="alert alert-danger d-flex align-items-center"
								role="alert">
								<i class="fas fa-exclamation-circle me-2"></i>
								<div>${mensajeError}</div>
							</div>
						</c:if>

						<form action="loginIntranet" method="post">

							<div class="mb-3">
								<label for="username" class="form-label text-muted">Usuario</label>
								<div class="input-group">
									<span class="input-group-text bg-light border-end-0"><i
										class="fas fa-user text-muted"></i></span> <input type="text"
										class="form-control border-start-0 bg-light" id="username"
										name="username" placeholder="Ingresa tu usuario" required
										autofocus>
								</div>
							</div>

							<div class="mb-4">
								<label for="password" class="form-label text-muted">Contraseña</label>
								<div class="input-group">
									<span class="input-group-text bg-light border-end-0"><i
										class="fas fa-lock text-muted"></i></span> <input type="password"
										class="form-control border-start-0 bg-light" id="password"
										name="password" placeholder="••••••••" required>
								</div>
							</div>

							<div class="d-grid mb-4">
								<button type="submit" class="btn btn-primary btn-lg shadow-sm">
									INGRESAR <i class="fas fa-sign-in-alt ms-2"></i>
								</button>
							</div>

							<div class="text-center">
								<a href="inicio"
									class="text-decoration-none text-muted small"> <i
									class="fas fa-arrow-left me-1"></i> Volver a la página
									principal
								</a>
							</div>

						</form>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>