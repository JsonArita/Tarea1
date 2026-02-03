package hn.uth;

import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ServletBinarios")

public class ServletBinarios extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operacion = request.getParameter("operacion");
        String numero = request.getParameter("numero");
        String resultado = "";

        switch (operacion) {
            case "binToDec":
                resultado = String.valueOf(Integer.parseInt(numero, 2));
                break;
            case "decToBin":
                resultado = Integer.toBinaryString(Integer.parseInt(numero));
                break;
        }

        response.setContentType("text/html");
 
        response.getWriter().println("<h2>Michael Turcios</h2>");
        response.getWriter().println("<h2>Cuenta: 202020010114</h2>");
        response.getWriter().println("<p>Operación realizada: " + operacion + "</p>");

        response.getWriter().println("<table border='1'>");
        response.getWriter().println("<tr><th>Entrada</th><th>Respuesta</th></tr>");
        response.getWriter().println("<tr><td>" + numero + "</td><td>" + resultado + "</td></tr>");
        response.getWriter().println("</table>");
    }
}