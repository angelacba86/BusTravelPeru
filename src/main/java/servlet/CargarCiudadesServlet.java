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
 * Servlet implementation class CargarCiudadesServlet
 */
@WebServlet("/CargarCiudades")
public class CargarCiudadesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
            System.out.println("1. Entrando al Servlet de prueba...");

            // A. LLAMAMOS A LA FÁBRICA (El Jefe)
            DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
            
            // B. PEDIMOS UN DAO DE CIUDAD (El Cocinero)
            CiudadDao dao = factory.getCiudadDao();
            
            // C. EJECUTAMOS LA CONSULTA (Traer lista de la BD)
            List<Ciudad> listaTraidaDeBD = dao.listar();
            
            // Verificación en consola (Mírala en Eclipse abajo)
            System.out.println("2. Ciudades encontradas: " + listaTraidaDeBD.size());
            for (Ciudad c : listaTraidaDeBD) {
                System.out.println(" - " + c.getName());
            }

            // D. GUARDAMOS LA LISTA EN EL "REQUEST"
            // El request es como una mochila que viaja del Servlet al JSP.
            // Le ponemos la etiqueta "misCiudades" para encontrarla luego.
            request.setAttribute("misCiudades", listaTraidaDeBD);
            
            // E. MANDAMOS TODO AL JSP
            // Esto abre la página "prueba.jsp" pasándole los datos.
            request.getRequestDispatcher("prueba.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("ERROR GRAVE: " + e.getMessage());
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
