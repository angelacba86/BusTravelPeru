<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="componentes/header.jsp">
	<jsp:param name="estiloPagina" value="index.css" />
</jsp:include>

<div class="container mt-5 flex-grow-1">
	<h2 class="mb-4">Viajes Disponibles</h2>

	<c:if test="${empty resultadosViajes}">
		<div class="alert alert-warning">
			No se encontraron viajes para los criterios seleccionados. <a
				href="index.jsp">Intentar nueva búsqueda</a>.
		</div>
	</c:if>

	<div class="row">
		<c:forEach items="${resultadosViajes}" var="v">
			<div class="col-md-12 mb-3">
				<div class="card shadow-sm">
					<div
						class="card-body d-flex justify-content-between align-items-center">

						<div>
							<h4 class="text-primary fw-bold mb-0">${v.horaSalida}</h4>

							<small class="text-muted">Bus Nro: ${v.idViaje}</small> <br>

							<span class="badge bg-info text-dark">
								${v.bus.servicioBus.tipoBus} </span>
						</div>

						<div class="text-center px-4">
							<p class="mb-0 fw-bold">
								${v.ruta.terminalSalida.ciudad.name} <span class="text-muted">➝</span>
								${v.ruta.terminalLlegada.ciudad.name}
							</p>

							<small class="text-muted">Duración: ${v.ruta.duracion}</small>
						</div>

						<div class="text-end">
							<h3 class=" fw-bold">S/ ${v.precio}</h3>
							<p class="text-muted small mb-1">Asientos libres:
								${v.asientosDisponibles}</p>

							<form action="asiento" method="GET">
								<input type="hidden" name="idViaje" value="${v.idViaje}">
								<button class="btn btn-danger btn-lg">Elegir Asientos</button>
							</form>
						</div>

					</div>
				</div>
			</div>
		</c:forEach>
	</div>

</div>

<jsp:include page="componentes/footer.jsp" />