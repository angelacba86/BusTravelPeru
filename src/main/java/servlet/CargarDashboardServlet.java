package servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dto.ResumenDashboard;
import persistencia.DAOFactory;
import persistencia.dao.DashboardDao;

@WebServlet("/CargarDashboard")
public class CargarDashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
        DashboardDao dao = factory.getDashboardDao();

        ResumenDashboard resumen = dao.obtenerResumen();

        request.setAttribute("misDatos", resumen);
        request.getRequestDispatcher("intranet/dashboard.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}