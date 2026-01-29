package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import persistencia.DAOFactory;
import persistencia.dao.ViajeDao;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import dto.Viaje;

/**
 * Servlet implementation class BuscarViajeServlet
 */
@WebServlet("/buscarViaje")
public class BuscarViajeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public BuscarViajeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String origenStr = request.getParameter("idOrigen");
		String destinoStr = request.getParameter("idDestino");
		String fechaStr = request.getParameter("fechaSalida");
		
		System.out.println("DEBUG PARAMETROS:");
		System.out.println(" - Origen: " + origenStr);
		System.out.println(" - Destino: " + destinoStr);
		System.out.println(" - Fecha: " + fechaStr);
		
		try {
			if (origenStr != null && destinoStr != null && fechaStr != null && !fechaStr.isEmpty()) {
				int idOrigen = Integer.parseInt(origenStr);
				int idDestino = Integer.parseInt(destinoStr);
				Date fecha = Date.valueOf(fechaStr);

				DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
				ViajeDao dao = factory.getViajeDao();
				List<Viaje> listaViajes = dao.buscarViajes(idOrigen, idDestino, fecha);
				
				if (listaViajes == null) {
				    System.out.println("La lista es NULL (Peligro)");
				} else {
				    System.out.println("Tamaño de lista encontrada: " + listaViajes.size());
				}
				
				request.setAttribute("resultadosViajes", listaViajes);
			}
			request.getRequestDispatcher("resultados.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
            response.sendRedirect("index.jsp?error=datosInvalidos");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
