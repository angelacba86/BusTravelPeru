package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import persistencia.DAOFactory;
import persistencia.dao.CiudadDao;

import java.io.IOException;
import java.util.List;

import dto.Ciudad;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet("/inicio")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public HomeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			DAOFactory factory= DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
			CiudadDao ciudadDao= factory.getCiudadDao();
			List<Ciudad> listaCiudades = ciudadDao.listar();
			
			request.setAttribute("ciudades", listaCiudades);
			
			request.getRequestDispatcher("/index.jsp").forward(request, response);
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("ERROR GRAVE: " + e.getMessage());
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
