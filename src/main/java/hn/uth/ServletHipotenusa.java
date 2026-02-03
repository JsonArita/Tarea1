package hn.uth;

import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ServletHipotenusa")

public class ServletHipotenusa extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double a = Double.parseDouble(request.getParameter("a"));
        double b = Double.parseDouble(request.getParameter("b"));

        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Michael Turcios</h2>");
        out.println("<h2>Cuenta: 2020010114</h2>");
        out.println("<p>Operación realizada: Cálculo de Hipotenusa</p>");

        out.println("<table border='1'>");
        out.println("<tr><th>Entrada</th><th>Respuesta</th></tr>");
        out.println("<tr><td>a = " + a + ", b = " + b + "</td><td>" + c + "</td></tr>");
        out.println("</table>");
        
        
    }
}