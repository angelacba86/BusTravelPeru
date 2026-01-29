<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirmación de Compra - BusTravel Perú</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<jsp:include page="componentes/header.jsp" />
<body class="bg-white d-flex flex-column min-vh-100">

	<div class="container mt-5 flex-grow-1">
		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="card shadow-lg border-0 rounded-4 text-center p-4">
					<div class="card-body">
						<div class="mb-4">
							<i class="fas fa-check-circle text-success"
								style="font-size: 5rem;"></i>
						</div>

						<h2 class="fw-bold text-success mb-3">¡Venta Completada!</h2>

						<p class="text-muted mb-4">
							Tu compra se ha procesado correctamente. Hemos enviado una copia
							de los detalles al correo: <br>
							<%
							String email = request.getParameter("email");
							if (email == null)
								email = "tu correo";
							%>
							<span class="fw-bold text-dark"><%=email%></span>
						</p>

						<div class="d-grid gap-3 col-10 mx-auto">
							<a href="descargarBoleto?email=<%=email%>"
								class="btn btn-danger btn-lg shadow-sm"> <i
								class="fas fa-file-pdf me-2"></i> Descargar Boleto (PDF)
							</a> <a href="inicio" class="btn btn-outline-secondary"> <i
								class="fas fa-home me-2"></i> Volver al Inicio
							</a>
						</div>
					</div>
					<div class="card-footer bg-white border-0 text-muted small mt-3">
						Gracias por confiar en <strong>PeruBusTravel</strong>
					</div>
				</div>
			</div>
		</div>
	</div>

	<jsp:include page="componentes/footer.jsp" />

</body>
</html>