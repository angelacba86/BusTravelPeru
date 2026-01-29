package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import persistencia.DAOFactory;
import persistencia.dao.UsuarioDao;

import java.io.IOException;

import dto.Usuario;

@WebServlet("/loginIntranet") 
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        UsuarioDao dao = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL).getUsuarioDao();
        Usuario empleado = dao.login(user, pass);

        if (empleado != null) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogueado", empleado);

            response.sendRedirect(request.getContextPath() + "/CargarDashboard");
        } else {
            request.setAttribute("mensajeError", "Credenciales incorrectas");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}