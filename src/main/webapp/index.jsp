<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<jsp:include page="componentes/header.jsp">
	<jsp:param name="estiloPagina" value="index.css" />
</jsp:include>

<div class="hero-section">
	<div class="container">
		<div class="row justify-content-center">
			<div class="col-lg-10 text-center">
				<h1 class="fw-bold display-4 text-white">Viaja por todo el Perú</h1>
				<p class="lead text-white">Seguridad, confort y los mejores
					precios.</p>
			</div>
		</div>
	</div>
</div>

<div class="container flex-grow-1 mb-5">
	<div class="row justify-content-center">
		<div class="col-lg-10">

			<div class="overlap-card mb-5">
				<jsp:include page="componentes/buscador.jsp" />
			</div>

			<div class="row text-center py-5">
				<div class="col-md-4 mb-4">
					<div class="stat-item">
						<i class="fas fa-map-marker-alt stat-icon mb-3"></i>
						<h3 class="stat-number fw-bold">+ 8,000.00</h3>
						<p class="stat-label text-muted">VIAJES REALIZADOS</p>
					</div>
				</div>
				<div class="col-md-4 mb-4">
					<div class="stat-item">
						<i class="fas fa-bus stat-icon mb-3"></i>
						<h3 class="stat-number fw-bold">+ 150</h3>
						<p class="stat-label text-muted">BUSES MODERNOS</p>
					</div>
				</div>
				<div class="col-md-4 mb-4">
					<div class="stat-item">
						<i class="fas fa-user stat-icon mb-3"></i>
						<h3 class="stat-number fw-bold">+ 15,0000</h3>
						<p class="stat-label text-muted">CLIENTES SATISFECHOS</p>
					</div>
				</div>
			</div>

			<div class="mt-5 mb-5">
				<div class="d-flex justify-content-between align-items-center mb-4">
					<h3 class="fw-bold m-0" style="color: #333;">
						ENCUENTRA <span style="color: #0056b3;">TU DESTINO</span>
					</h3>

					<div>
						<button class="btn btn-outline-primary rounded-circle me-2"
							type="button" data-bs-target="#carruselDestinos"
							data-bs-slide="prev"
							style="width: 40px; height: 40px; padding: 0;">
							<i class="fas fa-chevron-left"></i>
						</button>
						<button class="btn btn-outline-primary rounded-circle"
							type="button" data-bs-target="#carruselDestinos"
							data-bs-slide="next"
							style="width: 40px; height: 40px; padding: 0;">
							<i class="fas fa-chevron-right"></i>
						</button>
					</div>
				</div>

				<div id="carruselDestinos" class="carousel slide"
					data-bs-ride="carousel" data-bs-interval="5000">
					<div class="carousel-inner">

						<div class="carousel-item active">
							<div class="row g-4">
								<div class="col-md-4">
									<div class="destination-card">
										<img src="recursos/img/cajamarca.jpg" alt="Cajamarca"
											class="img-fluid">
										<div class="destination-overlay">
											<h4>CAJAMARCA</h4>
										</div>
									</div>
								</div>
								<div class="col-md-4">
									<div class="destination-card">
										<img src="recursos/img/trujillo.jpg" alt="Trujillo"
											class="img-fluid">
										<div class="destination-overlay">
											<h4>TRUJILLO</h4>
										</div>
									</div>
								</div>
								<div class="col-md-4">
									<div class="destination-card">
										<img src="recursos/img/chiclayo.jpg" alt="Chiclayo"
											class="img-fluid">
										<div class="destination-overlay">
											<h4>CHICLAYO</h4>
										</div>
									</div>
								</div>
							</div>
						</div>
						<div class="carousel-item">
							<div class="row g-4">
								<div class="col-md-4">
									<div class="destination-card">
										<img src="recursos/img/chimbote.jpg" alt="Chimbote"
											class="img-fluid">
										<div class="destination-overlay">
											<h4>CHIMBOTE</h4>
										</div>
									</div>
								</div>
								<div class="col-md-4 d-none d-md-block">
									<div class="destination-card">
										<img src="recursos/img/lima.jpg" alt="Lima"
											class="img-fluid">
										<div class="destination-overlay">
											<h4>LIMA</h4>
										</div>
									</div>
									</div>
									<div class="col-md-4 d-none d-md-block">
										<div class="destination-card">
											<img src="recursos/img/piura.jpg" alt="Piura"
												class="img-fluid">
											<div class="destination-overlay">
												<h4>PIURA</h4>
											</div>
										</div>
									</div>
							</div>
						</div>
					</div>
				</div>

			</div>
		</div>
		</div>
	</div>

	<jsp:include page="componentes/footer.jsp" />
	
	<script>
    document.addEventListener("DOMContentLoaded", () => {
        const statsSection = document.querySelector('.stat-item').closest('.row');
        const statItems = document.querySelectorAll('.stat-item');
        const counters = document.querySelectorAll('.stat-number');
        
        let activado = false;

        const animateCounters = () => {
            counters.forEach(counter => {
                const originalText = counter.innerText;
                const target = parseFloat(originalText.replace(/[^0-9.]/g, ''));
                if (isNaN(target)) return;
                const duration = 2000; 
                const increment = target / (duration / 16); 
                let current = 0;
                const updateCount = () => {
                    current += increment;
                    if (current < target) {
                        const esDecimal = originalText.includes('.00');
                        counter.innerText = "+ " + current.toLocaleString('en-US', {
                            minimumFractionDigits: esDecimal ? 2 : 0,
                            maximumFractionDigits: esDecimal ? 2 : 0
                        });    
                        requestAnimationFrame(updateCount);
                    } else {
                        counter.innerText = originalText;
                    }
                };
                updateCount();
            });
        };
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting && !activado) {

                    statItems.forEach((item, index) => {
                        setTimeout(() => {
                            item.classList.add('visible');
                        }, index * 200); 
                    });
                    animateCounters();
                    activado = true; 
                }
            });
        }, { threshold: 0.5 }); 

        if (statsSection) {
            observer.observe(statsSection);
        }
    });
</script>