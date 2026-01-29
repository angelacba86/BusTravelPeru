<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de Horarios - BusTravel</title>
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
				<h3>BusTravel</h3>
			</div>
			<ul class="list-unstyled components">
				<li><a
					href="${pageContext.request.contextPath}/CargarDashboard"><i
						class="fas fa-home me-2"></i>Inicio</a></li>

				<li><a href="${pageContext.request.contextPath}/CiudadServlet"><i
						class="fas fa-map-marked-alt me-2"></i>Ciudades</a></li>
				<li><a href="${pageContext.request.contextPath}/BusServlet"><i
						class="fas fa-bus me-2"></i>Buses</a></li>
				<li class="active"><a href="#"><i class="fas fa-clock me-2"></i>Horarios</a></li>

				<li><a href="${pageContext.request.contextPath}/LogoutServlet"
					class="text-danger"><i class="fas fa-power-off me-2"></i>Salir</a></li>
			</ul>
		</nav>

		<div id="content" class="p-4">
			<h2 class="mb-4">Programación de Salidas</h2>

			<div class="row">
				<div class="col-md-3">
					<div class="card shadow-sm sticky-top"
						style="top: 20px; z-index: 100;">
						<div class="card-header bg-success text-white">
							<i class="fas fa-plus-circle me-2"></i>Nuevo Viaje
						</div>
						<div class="card-body">
							<form action="${pageContext.request.contextPath}/ViajeServlet"
								method="post">

								<div class="mb-2">
									<label class="form-label small fw-bold">ID Ruta (1-8):</label>
									<input type="number" name="idRuta" class="form-control"
										required placeholder="Ej: 1">
									<div class="form-text" style="font-size: 11px;">
										nos falta traer las ciudades</div>
								</div>

								<div class="mb-2">
									<label class="form-label small fw-bold">ID Bus (1-8):</label> <input
										type="number" name="idBus" class="form-control" required
										placeholder="Ej: 7">
									<div class="form-text" style="font-size: 11px;">
										nos falta traer el modelo</div>
								</div>

								<div class="mb-2">
									<label class="form-label small fw-bold">Fecha Salida:</label> <input
										type="date" name="fecha" class="form-control" required>
								</div>

								<div class="mb-2">
									<label class="form-label small fw-bold">Hora Salida:</label> <input
										type="time" name="hora" class="form-control" required>
								</div>

								<div class="mb-3">
									<label class="form-label small fw-bold">Precio (S/.):</label> <input
										type="number" name="precio" step="0.01" class="form-control"
										required value="50.00">
								</div>

								<button type="submit" class="btn btn-success w-100">
									<i class="fas fa-check me-2"></i>Programar
								</button>
							</form>
						</div>
					</div>
				</div>

				<div class="col-md-9">
					<div class="card shadow-sm">
						<div class="card-body p-0">
							<div class="table-responsive"
								style="max-height: 500px; overflow-y: auto;">
								<table class="table table-striped table-hover align-middle mb-0">
									<thead class="table-dark sticky-top">
										<tr>
											<th>Fecha</th>
											<th>Hora</th>
											<th>Ruta</th>
											<th>Bus</th>
											<th>Precio</th>
											<th class="text-center">Disp.</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="v" items="${listaViajes}">
											<tr>
												<td>${v.fechaSalida}</td>
												<td>${v.horaSalida}</td>

												<td><span class="badge bg-primary text-wrap"
													style="width: 140px;"> ${v.nombreRuta} </span></td>

												<td><i class="fas fa-bus text-muted me-1"></i> <strong>${v.bus.placa}</strong>
												</td>

												<td class="text-success fw-bold">S/. ${v.precio}</td>

												<td class="text-center"><c:choose>
														<c:when test="${v.asientosDisponibles > 20}">
															<span class="badge bg-success rounded-pill">${v.asientosDisponibles}</span>
														</c:when>
														<c:when test="${v.asientosDisponibles > 5}">
															<span class="badge bg-warning text-dark rounded-pill">${v.asientosDisponibles}</span>
														</c:when>
														<c:otherwise>
															<span class="badge bg-danger rounded-pill">${v.asientosDisponibles}</span>
														</c:otherwise>
													</c:choose></td>
											</tr>
										</c:forEach>

										<c:if test="${empty listaViajes}">
											<tr>
												<td colspan="6" class="text-center py-5 text-muted"><i
													class="fas fa-calendar-times fa-2x mb-3"></i><br> No
													hay viajes programados próximamente.</td>
											</tr>
										</c:if>
									</tbody>
								</table>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>