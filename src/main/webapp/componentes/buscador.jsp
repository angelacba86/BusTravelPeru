<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<div class="search-card text-dark">
	<form action="buscarViaje" method="get">
		<div class="row g-4 mb-4 align-items-end">

			<div class="col-md-6">
				<label class="form-label fw-bold"><i
					class="bi bi-geo-alt-fill"></i> Origen</label> 
					<select
					class="form-select form-select-lg" name="idOrigen" required>
					<option value="" selected disabled>Seleccione...</option>
					<c:forEach items="${ciudades}" var="c">
						<option value="${c.idCiudad}">${c.name}</option>
					</c:forEach>
				</select>
			</div>

			<div class="col-md-6">
				<label class="form-label fw-bold"><i class="bi bi-geo-alt"></i>
					Destino</label> 
					<select class="form-select form-select-lg" name="idDestino" required
					>
					<option value="" selected disabled>Seleccione...</option>
					<c:forEach items="${ciudades}" var="c">
						<option value="${c.idCiudad}">${c.name}</option>
					</c:forEach>
				</select>
			</div>
		</div>
		<div class="row g-4 mb-4 align-items-end">
			<div class="col-md-6">
				<label class="form-label fw-bold"><i
					class="bi bi-calendar-event"></i> Salida</label>
					 <input type="date"
					class="form-control form-control-lg" name="fechaSalida" required>
			</div>
			<div class="col-md-6">
				<label class="form-label fw-bold"><i
					class="bi bi-calendar-event"></i> Regreso (opcional)</label> 
					<input
					type="date" class="form-control form-control-lg" name="fechaLlegada"
					>
			</div>
		</div>
		<div class="row g-4 mb-4 align-items-end">
		<div class="col-md-3"></div>
			<div class="col-md-6">
				<div class="d-grid">
					<button type="submit" class="btn btn-primary btn-lg">Buscar</button>
				</div>
			</div>
			<div class="col-md-3"></div>
		</div>
	</form>
</div>