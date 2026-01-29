package servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dto.Bus;
import dto.Servicio_bus; 
import persistencia.DAOFactory;
import persistencia.dao.BusDao;

@WebServlet("/BusServlet")
public class BusServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");
        BusDao dao = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL).getBusDao();

        if (accion == null || accion.equals("listar")) {
            List<Bus> lista = dao.listar();
            request.setAttribute("listaBuses", lista);
            request.getRequestDispatcher("intranet/gestionBuses.jsp").forward(request, response);
            
        } else if (accion.equals("eliminar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);

            response.sendRedirect("BusServlet?accion=listar");
            
        } else if (accion.equals("editar")) {
            int id = Integer.parseInt(request.getParameter("id"));
            Bus b = dao.buscar(id);
            

            request.setAttribute("busEditar", b);

            List<Bus> lista = dao.listar();
            request.setAttribute("listaBuses", lista);
            
            request.getRequestDispatcher("intranet/gestionBuses.jsp").forward(request, response);        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String placa = request.getParameter("placa");
        String marca = request.getParameter("marca");
        

        int idServicio = Integer.parseInt(request.getParameter("idServicio"));
        
        Servicio_bus sb = new Servicio_bus();
        sb.setIdServicio_bus(idServicio); 
        
   
        Bus b = new Bus();
        b.setPlaca(placa);
        b.setMarca(marca);
        b.setServicioBus(sb); 
        

        String idStr = request.getParameter("idBus");
        BusDao dao = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL).getBusDao();

        if (idStr != null && !idStr.isEmpty()) {

            b.setIdBus(Integer.parseInt(idStr));
            dao.actualizar(b);
        } else {
            dao.crear(b);
        }
        

        response.sendRedirect("BusServlet?accion=listar");
    }
}
