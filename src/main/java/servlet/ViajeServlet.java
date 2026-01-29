package servlet;

import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dto.Bus;
import dto.Ruta;
import dto.Viaje;
import persistencia.DAOFactory;
import persistencia.dao.ViajeDao;

@WebServlet("/ViajeServlet")
public class ViajeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public ViajeServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ViajeDao dao = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL).getViajeDao();
	
		List<Viaje> lista = dao.listar();

		request.setAttribute("listaViajes", lista);
		request.getRequestDispatcher("intranet/gestionViajes.jsp").forward(request, response);	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			
			int idBus = Integer.parseInt(request.getParameter("idBus"));
			int idRuta = Integer.parseInt(request.getParameter("idRuta"));
			
			double precio = Double.parseDouble(request.getParameter("precio"));
			String fechaStr = request.getParameter("fecha"); // Viene como "2025-01-20"
			String horaStr = request.getParameter("hora");   // Viene como "14:30"

			Date fechaSql = Date.valueOf(fechaStr);
			
			if (horaStr.length() == 5) {
				horaStr += ":00";
			}
			Time horaSql = Time.valueOf(horaStr);

			
			Bus bus = new Bus();
			bus.setIdBus(idBus);
			
			Ruta ruta = new Ruta();
			ruta.setIdRuta(idRuta);
			
			Viaje v = new Viaje();
			v.setBus(bus);       
			v.setRuta(ruta);     
			v.setFechaSalida(fechaSql);
			v.setHoraSalida(horaSql);
			v.setPrecio(precio);
			
			ViajeDao dao = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL).getViajeDao();
			dao.crear(v);
			
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error al guardar viaje: " + e.getMessage());
		}
		
		response.sendRedirect("ViajeServlet");
	}

}
