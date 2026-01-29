<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="componentes/header.jsp">
	<jsp:param name="estiloPagina" value="index.css" />
</jsp:include>

<%
String idViaje = request.getParameter("idViaje");
String asientosStr = request.getParameter("asientosElegidos");
String[] listaAsientos = asientosStr != null ? asientosStr.split(",") : new String[0];
String precioStr = request.getParameter("precioUnitario");
double precio = (precioStr != null && !precioStr.isEmpty()) ? Double.parseDouble(precioStr) : 0.0;
double totalPagar = precio * listaAsientos.length;
%>

<div class="container mt-5 flex-grow-1">
	<div class="row justify-content-center">
		<div class="col-md-10">
			<h2 class="mb-4 text-center">Datos de los Pasajeros</h2>
			<p class="text-center text-muted mb-5">Por favor, ingresa los
				datos de identidad de cada persona que viajará.</p>

			<form action="comprar" method="POST"
				class="needs-validation">

				<input type="hidden" name="idViaje" value="<%=idViaje%>"> <input
					type="hidden" name="asientosElegidos" value="<%=asientosStr%>">

				<%
				int i = 1;
				for (String asiento : listaAsientos) {
				%>

				<div class="card shadow-sm mb-4 border-primary">
					<div
						class="card-header bg-primary text-white d-flex justify-content-between">
						<h5 class="mb-0">
							Pasajero
							<%=i%></h5>
						<span class="badge bg-light text-primary">Asiento #<%=asiento%></span>
					</div>

					<div class="card-body">
						<div class="row g-3">
							<div class="col-md-3">
								<label class="form-label fw-bold">Tipo Doc.</label> <select
									class="form-select" name="tiposDoc" required>
									<option value="1">DNI</option>
									<option value="2">Pasaporte</option>
									<option value="3">Carnet Ext.</option>
								</select>
							</div>

							<div class="col-md-3">
								<label class="form-label fw-bold">Nro. Documento</label> <input
									type="text" class="form-control" name="dnis" required
									maxlength="15" placeholder="Ej: 70112233">
							</div>

							<div class="col-md-3">
								<label class="form-label fw-bold">F. Nacimiento</label> <input
									type="date" class="form-control" name="fechasNac" required>
							</div>

							<div class="col-md-3">
								<label class="form-label fw-bold">Género</label> <select
									class="form-select" name="generos" required>
									<option value="" selected disabled>Seleccionar...</option>
									<option value="M">Masculino</option>
									<option value="F">Femenino</option>
								</select>
							</div>

							<div class="col-md-6">
								<label class="form-label fw-bold">Nombres</label> <input
									type="text" class="form-control" name="nombres" required
									placeholder="Ej: Juan Carlos">
							</div>

							<div class="col-md-6">
								<label class="form-label fw-bold">Apellidos</label> <input
									type="text" class="form-control" name="apellidos" required
									placeholder="Ej: Pérez Rodríguez">
							</div>
						</div>
					</div>
				</div>

				<%
				i++;
				}
				%>

				<div
					class="card shadow-sm mb-5 bg-light border-start border-5 border-success">
					<div class="card-body p-4">
						<h4 class="card-title text-success mb-3">Datos de Contacto</h4>
						<p class="text-muted small">A este correo y teléfono
							enviaremos los boletos y notificaciones.</p>

						<div class="row g-3">
							<div class="col-md-6">
								<label class="form-label fw-bold">Correo Electrónico</label> <input
									type="email" class="form-control form-control-lg"
									name="emailContacto" required placeholder="nombre@ejemplo.com">
							</div>
							<div class="col-md-6">
								<label class="form-label fw-bold">Teléfono / Celular</label> <input
									type="tel" class="form-control form-control-lg"
									name="telefonoContacto" required placeholder="Ej: 999 123 456">
							</div>
						</div>
					</div>
				</div>
				<div class="card shadow border-0 mb-4 bg-primary text-white">
					<div class="card-body p-4">
						<div class="d-flex justify-content-between align-items-center">
							<div>
								<h5 class="mb-1">Total a Pagar</h5>
								<p class="mb-0 text-white-50 small">
									<%=listaAsientos.length%>
									pasajes x S/
									<%=String.format("%.2f", precio)%>
								</p>
							</div>
							<div class="text-end">
								<h2 class="fw-bold mb-0">
									S/
									<%=String.format("%.2f", totalPagar)%></h2>
							</div>
						</div>
					</div>
				</div>

				<div class="d-grid gap-2 d-md-flex justify-content-md-end mb-5">
				</div>
				<div class="card shadow-sm mb-4 border-secondary">
					<div class="card-header bg-secondary text-white">
						<h5 class="mb-0">
							<i class="fas fa-file-invoice-dollar me-2"></i> Comprobante de
							Pago
						</h5>
					</div>
					<div class="card-body">

						<div class="mb-3">
							<label class="form-label fw-bold d-block">¿Qué tipo de
								comprobante necesitas?</label>
							<div class="form-check form-check-inline">
								<input class="form-check-input" type="radio"
									name="tipoComprobante" id="rbBoleta" value="B" checked
									onclick="toggleFactura(false)"> <label
									class="form-check-label" for="rbBoleta">Boleta de Venta</label>
							</div>
							<div class="form-check form-check-inline">
								<input class="form-check-input" type="radio"
									name="tipoComprobante" id="rbFactura" value="F"
									onclick="toggleFactura(true)"> <label
									class="form-check-label" for="rbFactura">Factura</label>
							</div>
						</div>

						<div id="seccionFactura" style="display: none;"
							class="p-3 bg-light rounded border">
							<div class="row g-3">
								<div class="col-md-4">
									<label class="form-label fw-bold">R.U.C.</label> <input
										type="text" class="form-control" name="ruc" id="inputRuc"
										maxlength="11" placeholder="20...">
								</div>
								<div class="col-md-8">
									<label class="form-label fw-bold">Razón Social</label> <input
										type="text" class="form-control" name="razonSocial"
										id="inputRazon" placeholder="Nombre de la empresa">
								</div>
								<div class="col-md-12">
									<label class="form-label fw-bold">Dirección Fiscal</label> <input
										type="text" class="form-control" name="direccionFiscal"
										id="inputDireccion"
										placeholder="Av. Principal 123, Distrito...">
								</div>
							</div>
						</div>
					</div>
				</div>

				<div class="card shadow-sm mb-5 border-success">
					<div class="card-header bg-success text-white">
						<h5 class="mb-0">
							<i class="fas fa-credit-card me-2"></i> Método de Pago
						</h5>
					</div>
					<div class="card-body">
						<div class="row text-center">
							<div class="col-md-4 mb-2">
								<input type="radio" class="btn-check" name="medioPago"
									id="pagoTarjeta" value="1" checked> <label
									class="btn btn-outline-success w-100 p-3" for="pagoTarjeta">
									<i class="fas fa-credit-card fa-2x mb-2"></i><br>Tarjeta
									Crédito/Débito
								</label>
							</div>
							<div class="col-md-4 mb-2">
								<input type="radio" class="btn-check" name="medioPago"
									id="pagoYape" value="2"> <label
									class="btn btn-outline-primary w-100 p-3" for="pagoYape"
									style="border-color: #742774; color: #742774;"> <i
									class="fas fa-mobile-alt fa-2x mb-2"></i><br>Yape
								</label>
							</div>
							<div class="col-md-4 mb-2">
								<input type="radio" class="btn-check" name="medioPago"
									id="pagoPlin" value="3"> <label
									class="btn btn-outline-info w-100 p-3" for="pagoPlin">
									<i class="fas fa-mobile-alt fa-2x mb-2"></i><br>Plin
								</label>
							</div>
						</div>
					</div>
				</div>
				<div class="d-grid gap-2 d-md-flex justify-content-md-end mb-5">
					<a href="javascript:history.back()"
						class="btn btn-outline-secondary btn-lg px-4 me-md-2">Volver</a>
					<button type="submit"
						class="btn btn-success btn-lg px-5 fw-bold shadow">IR A
						PAGAR</button>
				</div>

			</form>


		</div>
	</div>
</div>

<jsp:include page="componentes/footer.jsp" />
<script>
	function toggleFactura(mostrar) {
		const divFactura = document.getElementById('seccionFactura');
		const inputRuc = document.getElementById('inputRuc');
		const inputRazon = document.getElementById('inputRazon');
		const inputDireccion= document.getElementById('inputDireccion');
		if (mostrar) {
			divFactura.style.display = 'block';
			inputRuc.required = true; 
			inputRazon.required = true;
			inputDireccion.required = true;
		} else {
			divFactura.style.display = 'none';
			inputRuc.required = false;
			inputRazon.required = false;
			inputRuc.value = ""; 
			inputRazon.value = "";
			inputDireccion.value = "";
		}
	}
</script>