package controller;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {
        String usuario = request.getParameter("usuario");
        String senha = request.getParameter("senha");
        if(usuario.equals("admin") &&
           senha.equals("admin123")) {
            request.setAttribute("usuario", usuario);
            request.getRequestDispatcher("welcome.jsp")
                   .forward(request, response);
        } else {
            response.sendRedirect("login.jsp?erro=1");
        }
    }
}