<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de Buses - BusTravel</title>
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
				<li class="active"><a href="#"><i class="fas fa-bus me-2"></i>Buses</a></li>
				<li><a href="${pageContext.request.contextPath}/ViajeServlet"><i
						class="fas fa-clock me-2"></i>Horarios</a></li>

				<li><a href="${pageContext.request.contextPath}/LogoutServlet"
					class="text-danger"><i class="fas fa-power-off me-2"></i>Salir</a></li>
			</ul>
		</nav>

		<div id="content" class="p-4">
			<h2 class="mb-4">Mantenimiento de Flota</h2>

			<div class="row">
				<div class="col-md-4">
					<div class="card shadow-sm sticky-top"
						style="top: 20px; z-index: 1;">
						<div class="card-header bg-primary text-white">
							<i class="fas fa-pen me-2"></i> ${busEditar != null ? 'Editar Bus' : 'Registrar Nuevo Bus'}
						</div>
						<div class="card-body">
							<form action="${pageContext.request.contextPath}/BusServlet"
								method="post">
								<input type="hidden" name="idBus" value="${busEditar.idBus}">

								<div class="mb-3">
									<label class="form-label">Placa del Bus:</label> <input
										type="text" name="placa" class="form-control" required
										value="${busEditar.placa}" placeholder="Ej: A1B-202"
										maxlength="15">
								</div>

								<div class="mb-3">
									<label class="form-label">Marca / Modelo:</label> <input
										type="text" name="marca" class="form-control" required
										value="${busEditar.marca}" placeholder="Ej: Volvo 9700"
										maxlength="80">
								</div>

								<div class="mb-3">
									<label class="form-label">Tipo de Servicio:</label> <select
										name="idServicio" class="form-select">
										<option value="1"
											${busEditar.servicioBus.idServicio_bus == 1 ? 'selected' : ''}>
											Económico</option>
										<option value="2"
											${busEditar.servicioBus.idServicio_bus == 2 ? 'selected' : ''}>
											Imperial</option>
									</select>
								</div>

								<div class="d-grid gap-2">
									<button type="submit" class="btn btn-primary">
										<i class="fas fa-save me-2"></i>Guardar Bus
									</button>

									<c:if test="${busEditar != null}">
										<a href="BusServlet?accion=listar" class="btn btn-secondary">
											Cancelar Edición </a>
									</c:if>
								</div>
							</form>
						</div>
					</div>
				</div>

				<div class="col-md-8">
					<div class="card shadow-sm">
						<div class="card-body">
							<div class="table-responsive">
								<table class="table table-hover align-middle">
									<thead class="table-light">
										<tr>
											<th>ID</th>
											<th>Placa</th>
											<th>Marca</th>
											<th>Servicio</th>
											<th class="text-end">Acciones</th>
										</tr>
									</thead>
									<tbody>
										<c:forEach var="b" items="${listaBuses}">
											<tr>
												<td>#${b.idBus}</td>
												<td class="fw-bold text-primary">${b.placa}</td>
												<td>${b.marca}</td>
												<td><c:choose>
														<c:when test="${b.servicioBus.idServicio_bus == 2}">
															<span class="badge bg-warning text-dark"> <i
																class="fas fa-crown me-1"></i>${b.servicioBus.tipoBus}
															</span>
														</c:when>
														<c:otherwise>
															<span class="badge bg-secondary"> <i
																class="fas fa-users me-1"></i>${b.servicioBus.tipoBus}
															</span>
														</c:otherwise>
													</c:choose></td>
												<td class="text-end"><a
													href="BusServlet?accion=editar&id=${b.idBus}"
													class="btn btn-sm btn-outline-primary" title="Editar">
														<i class="fas fa-edit"></i>
												</a> <a href="BusServlet?accion=eliminar&id=${b.idBus}"
													class="btn btn-sm btn-outline-danger"
													onclick="return confirm('¿Estás seguro de eliminar el bus ${b.placa}?');"
													title="Eliminar"> <i class="fas fa-trash"></i>
												</a></td>
											</tr>
										</c:forEach>

										<c:if test="${empty listaBuses}">
											<tr>
												<td colspan="5" class="text-center py-4 text-muted">No
													hay buses registrados en la flota.</td>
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