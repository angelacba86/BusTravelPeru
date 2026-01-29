package servlet;

import java.io.IOException;
import java.util.List;
import dto.Viaje;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import persistencia.DAOFactory;
import persistencia.dao.ViajeDao;

@WebServlet("/asiento")
public class SeleccionAsientoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        // 1. Recibir el ID del viaje seleccionado
        String idViajeStr = request.getParameter("idViaje");
        
        if(idViajeStr != null) {
            int idViaje = Integer.parseInt(idViajeStr);
            
            DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
            ViajeDao dao = factory.getViajeDao();
            

            request.setAttribute("idViajeSeleccionado", idViaje); // Pasamos al menos el ID

            // 3. OBTENER LA LISTA NEGRA (Asientos Ocupados)
            Viaje viaje = dao.obtenerViajePorId(idViaje);
            List<Integer> ocupados = dao.obtenerAsientosOcupados(idViaje);
            
            // 4. Enviar a la vista
            request.setAttribute("asientosOcupados", ocupados);
            request.setAttribute("idViajeSeleccionado", idViaje);
            request.setAttribute("viaje", viaje);
            request.getRequestDispatcher("seleccion_asiento.jsp").forward(request, response);
        } else {
            response.sendRedirect("index.jsp");
        }
    }
}
