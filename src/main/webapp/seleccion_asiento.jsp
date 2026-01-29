<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<jsp:include page="componentes/header.jsp">
    <jsp:param name="estiloPagina" value="resultados.css" />
</jsp:include>

<div class="container mt-5 flex-grow-1">
    
    <div class="row">
        <div class="col-md-5 mb-4">
            <h2 class="mb-3">Elige tus asientos</h2>
            <p class="text-muted">Selecciona hasta <strong>4 asientos</strong> para continuar con la compra.</p>
            
            <div class="simbologia mb-4 p-3 bg-light rounded shadow-sm">
                <div class="d-flex justify-content-between">
                    <div><span class="dot bg-success"></span> Libre</div>
                    <div><span class="dot bg-secondary" style="opacity: 0.5"></span> Ocupado</div>
                    <div><span class="dot bg-warning"></span> Tu Selección</div>
                </div>
            </div>

            <form action="registro_pasajero.jsp" method="POST" id="formCompra">
                <input type="hidden" name="idViaje" value="${idViajeSeleccionado}">
                <input type="hidden" name="asientosElegidos" id="inputAsientos"> 
                <input type="hidden" name="precioUnitario" value="${viaje.precio}">
                
                <div class="card shadow-sm border-0 mb-3" id="resumenSeleccion" style="display:none;">
                    <div class="card-body bg-primary text-white rounded">
                        <small class="text-white-50">Asientos seleccionados:</small>
                        <h5 class="mb-0 mt-1"><strong id="txtAsientos" class="fs-4">--</strong></h5>
                        <div class="mt-2 text-end">
                            <small id="txtCantidad" class="badge bg-white text-primary">0 seleccionados</small>
                        </div>
                    </div>
                </div>

                <button type="submit" class="btn btn-dark btn-lg w-100" id="btnContinuar" disabled>
                    Continuar
                </button>
            </form>
        </div>

        <div class="col-md-7">
            <div class="bus-contenedor">
                <div class="bus-grid">
                    <div class="chofer">Frente del Bus</div>

                    <c:forEach var="i" begin="1" end="40">
                        
                        <c:choose>
                            <c:when test="${asientosOcupados.contains(i)}">
                                <div class="asiento ocupado" title="No disponible">${i}</div>
                            </c:when>
                            <c:otherwise>
                                <div class="asiento libre" onclick="seleccionarAsiento(${i}, this)">
                                    ${i}
                                </div>
                            </c:otherwise>
                        </c:choose>

                        <c:if test="${i % 4 == 2}">
                           <div class="pasillo"></div>
                        </c:if>

                    </c:forEach>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    // Configuración
    const MAX_ASIENTOS = 4;
    let seleccionados = []; 

    function seleccionarAsiento(numero, elementoDiv) {
        
        // 1. Verificar si el asiento YA estaba seleccionado
        const index = seleccionados.indexOf(numero);

        if (index > -1) {
            // === DESELECCIONAR (Ya estaba en la lista) ===
            seleccionados.splice(index, 1); // Lo borramos del array
            
            // Restauramos el estilo visual a 'libre'
            elementoDiv.classList.remove('seleccionado');
            elementoDiv.classList.add('libre');

        } else {
            // === SELECCIONAR (Es nuevo) ===
            
            // a) Validar máximo permitido
            if (seleccionados.length >= MAX_ASIENTOS) {
                alert("Solo puedes seleccionar un máximo de " + MAX_ASIENTOS + " asientos.");
                return; // Detenemos la función aquí
            }

            // b) Agregamos al array
            seleccionados.push(numero);

            // c) Cambiamos el estilo visual
            elementoDiv.classList.remove('libre');
            elementoDiv.classList.add('seleccionado');
        }

        // 2. Actualizar la interfaz
        actualizarFormulario();
    }

    function actualizarFormulario() {
        // A. Actualizar el Input Oculto (se envía como "4,5,6")
        document.getElementById("inputAsientos").value = seleccionados.join(",");

        // B. Actualizar Elementos Visuales
        const txtDisplay = document.getElementById("txtAsientos");
        const contenedorResumen = document.getElementById("resumenSeleccion");
        const btnContinuar = document.getElementById("btnContinuar");
        const txtCantidad = document.getElementById("txtCantidad");

        if (seleccionados.length > 0) {
            // Ordenamos visualmente los números (ej: 4, 5, 6)
            seleccionados.sort((a, b) => a - b);
            
            txtDisplay.innerText = "#" + seleccionados.join(", #");
            txtCantidad.innerText = seleccionados.length + (seleccionados.length === 1 ? " pasaje" : " pasajes");
            
            // Mostrar resumen y activar botón
            contenedorResumen.style.display = 'block';
            btnContinuar.disabled = false;
        } else {
            // Ocultar resumen y desactivar botón
            contenedorResumen.style.display = 'none';
            btnContinuar.disabled = true;
        }
    }
</script>

<jsp:include page="componentes/footer.jsp" />