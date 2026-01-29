package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import persistencia.DAOFactory;
import persistencia.dao.ViajeDao;

@WebServlet("/comprar")
public class ProcesarCompraServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ProcesarCompraServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // datos generales y de contacto
            int idViaje = Integer.parseInt(request.getParameter("idViaje"));
            String asientosStr = request.getParameter("asientosElegidos");
            
            String emailContacto = request.getParameter("emailContacto");
            String telefonoContacto = request.getParameter("telefonoContacto");

            //datos de facturación
            String tipoComprobante = request.getParameter("tipoComprobante"); // "B" o "F"
            String ruc = null;
            String razonSocial = null;
            String direccionFiscal = null;

            //si el usuario eligió factura
            if ("F".equals(tipoComprobante)) {
                ruc = request.getParameter("ruc");
                razonSocial = request.getParameter("razonSocial");
                direccionFiscal = request.getParameter("direccionFiscal");
            }

            //array de pasajeros
            String[] listaAsientos = asientosStr.split(",");
            String[] tiposDoc = request.getParameterValues("tiposDoc");
            String[] dnis = request.getParameterValues("dnis");
            String[] nombres = request.getParameterValues("nombres");
            String[] apellidos = request.getParameterValues("apellidos");
            String nacionalidadDefault = "Peruana";
            
            String[] fechasNac = request.getParameterValues("fechasNac");
            String[] generos = request.getParameterValues("generos");

            // Preparar el DAO
            DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
            ViajeDao dao = factory.getViajeDao();
            boolean todoExito = true;

            //para registrar cada pasaje
            for (int i = 0; i < listaAsientos.length; i++) {
                int nroAsiento = Integer.parseInt(listaAsientos[i]);
                
                // Viaje -> Contacto -> Facturación -> Pasajero
                boolean resultado = dao.registrarVenta(
                    idViaje, 
                    nroAsiento, 
                    emailContacto, 
                    telefonoContacto,
                    
                    // FACTURACIÓN
                    ruc,              
                    razonSocial,     
                    direccionFiscal,
                    
                    // PASAJERO 
                    Integer.parseInt(tiposDoc[i]),  
                    dnis[i], 
                    nombres[i], 
                    apellidos[i], 
                    nacionalidadDefault,
                    fechasNac[i], 
                    generos[i]
                );
                
                if (!resultado) {
                    todoExito = false;
                }
            }

            // redirección final
            if (todoExito) {
                response.sendRedirect("confirmacion.jsp?email=" + emailContacto);
            } else {
                request.setAttribute("mensajeError", "Lo sentimos, no se pudo completar la reserva de todos los asientos.");
                request.getRequestDispatcher("error_compra.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            // En caso de error técnico, enviamos a la página de error también
            request.setAttribute("mensajeError", "Ocurrió un error técnico: " + e.getMessage());
            request.getRequestDispatcher("error_compra.jsp").forward(request, response);
        }
    }
}
