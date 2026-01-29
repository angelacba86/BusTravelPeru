<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Intranet - BusTravel</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/recursos/css/dashboard.css">
</head>
<body>

	<div class="wrapper">

		<nav id="sidebar">
			<div class="sidebar-header">
				<h3>
					<i class="fas fa-bus-alt me-2"></i>BusTravel
				</h3>
				<small class="text-muted">Sistema Interno v1.0</small>
			</div>

			<ul class="list-unstyled components">

				<li class="active"><a href="CargarDashboard"><i
						class="fas fa-home me-2"></i> Resumen</a></li>

				<div class="sidebar-heading">VENTAS</div>
				<li><a href="#" target="_blank"><i
						class="fas fa-ticket-alt me-2"></i> Nueva Venta</a></li>
				<li><a href="#"><i class="fas fa-search me-2"></i> Buscar
						Boleto</a></li>
				<li><a href="#"><i class="fas fa-history me-2"></i> Mis
						Ventas</a></li>

				<c:if test="${sessionScope.usuarioLogueado.idRol == 1}">
					<div class="sidebar-heading">ADMINISTRACIÓN</div>
					<li><a href="BusServlet"><i class="fas fa-bus me-2"></i> Flota de Buses</a></li>
					<li><a href="ViajeServlet"><i class="fas fa-map-signs me-2"></i> Programación de Rutas</a></li>
					<li><a href="gestion_usuarios.jsp"><i
							class="fas fa-users-cog me-2"></i> Empleados</a></li>
					<li><a href="#"><i class="fas fa-chart-line me-2"></i>
							Reportes Financieros</a></li>
				</c:if>

				<li class="mt-5"><a href="${pageContext.request.contextPath}/LogoutServlet" class="text-danger"><i
						class="fas fa-power-off me-2"></i> Cerrar Sesión</a></li>
			</ul>
		</nav>

		<div id="content">

			<nav class="top-navbar">
				<button type="button" id="sidebarCollapse"
					class="btn btn-outline-secondary btn-sm d-md-none">
					<i class="fas fa-bars"></i>
				</button>

				<h4 class="m-0 text-secondary d-none d-md-block">Panel de
					Control</h4>

				<div class="dropdown">
					<a href="#"
						class="d-flex align-items-center text-decoration-none dropdown-toggle text-dark"
						id="userDropdown" data-bs-toggle="dropdown">
						<div class="me-2 text-end">
							<span class="d-block fw-bold small">${sessionScope.usuarioLogueado.nombres}</span>
							<span class="d-block small text-muted">${sessionScope.usuarioLogueado.nombreRol}</span>
						</div> <img
						src="https://ui-avatars.com/api/?name=${sessionScope.usuarioLogueado.nombres}&background=0D8ABC&color=fff"
						alt="User" class="rounded-circle" width="40">
					</a>
					<ul class="dropdown-menu dropdown-menu-end shadow border-0">
						<li><a class="dropdown-item" href="#">Mi Perfil</a></li>
						<li><hr class="dropdown-divider"></li>
						<li><a class="dropdown-item text-danger"
							href="${pageContext.request.contextPath}/LogoutServlet"><i class="fas fa-sign-out-alt me-2"></i>Salir</a></li>
					</ul>
				</div>
			</nav>

			<div class="main-content">

				<div class="row g-4">

					<div class="col-md-3">
						<div class="card card-stat p-3 h-100">
							<div class="d-flex justify-content-between align-items-center">
								<div>
									<p class="text-muted mb-1 small fw-bold">VENTAS DE HOY</p>
									<h3 class="fw-bold mb-0 text-primary">
										S/.
										<fmt:formatNumber value="${misDatos.totalVentasDia}"
											type="number" minFractionDigits="2" maxFractionDigits="2" />
									</h3>
								</div>
								<div class="icon-box bg-blue">
									<i class="fas fa-dollar-sign"></i>
								</div>
							</div>
						</div>
					</div>

					<div class="col-md-3">
						<div class="card card-stat p-3 h-100">
							<div class="d-flex justify-content-between align-items-center">
								<div>
									<p class="text-muted mb-1 small fw-bold">BOLETOS EMITIDOS</p>
									<h3 class="fw-bold mb-0 text-success">${misDatos.boletosVendidosDia}</h3>
								</div>
								<div class="icon-box bg-green">
									<i class="fas fa-ticket-alt"></i>
								</div>
							</div>
						</div>
					</div>

					<c:if test="${sessionScope.usuarioLogueado.idRol == 1}">
						<div class="col-md-3">
							<div class="card card-stat p-3 h-100">
								<div class="d-flex justify-content-between align-items-center">
									<div>
										<p class="text-muted mb-1 small fw-bold">BUSES DISPONIBLES</p>
										<h3 class="fw-bold mb-0 text-warning">${misDatos.busesActivos}</h3>
									</div>
									<div class="icon-box bg-yellow">
										<i class="fas fa-bus"></i>
									</div>
								</div>
							</div>
						</div>
					</c:if>

				</div>


			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	<script>
        document.getElementById('sidebarCollapse')?.addEventListener('click', function() {
            document.getElementById('sidebar').classList.toggle('active');
        });
    </script>

</body>
</html>