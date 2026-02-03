package hn.uth;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ServletNumeros")

public class ServletNumeros extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operacion = request.getParameter("operacion");

        int[] numeros = {
            Integer.parseInt(request.getParameter("n1")),
            Integer.parseInt(request.getParameter("n2")),
            Integer.parseInt(request.getParameter("n3")),
        };

        int resultado = 0;

        switch (operacion) {

            case "mayor":
                resultado = numeros[0];
                for (int i = 1; i < numeros.length; i++) {
                    if (numeros[i] > resultado)
                        resultado = numeros[i];
                }
                break;

            case "menor":
                resultado = numeros[0];
                for (int i = 1; i < numeros.length; i++) {
                    if (numeros[i] < resultado)
                        resultado = numeros[i];
                }
                break;

            case "repetido":
                int max = 0;
                for (int i = 0; i < numeros.length; i++) {
                    int count = 0;
                    for (int j = 0; j < numeros.length; j++) {
                        if (numeros[i] == numeros[j])
                            count++;
                    }
                    if (count > max) {
                        max = count;
                        resultado = numeros[i];
                    }
                }
                break;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Michael Turcios</h2>");
        out.println("<h2>Cuenta: 202020010114</h2>");
        out.println("<p>Operación realizada: " + operacion + "</p>");

        out.println("<table border='1'>");
        out.println("<tr><th>Entrada</th><th>Respuesta</th></tr>");
        out.println("<tr><td>");

        for (int n : numeros) out.print(n + " ");

        out.println("</td><td>" + resultado + "</td></tr>");
        out.println("</table>");
    }
}
