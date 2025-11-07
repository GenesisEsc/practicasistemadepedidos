package org.example.practicasistemadepedidos;

import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/form")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // IMPORTANTE: Configurar encoding para recibir bien los datos POST
        req.setCharacterEncoding("UTF-8");

        // Capturar parámetros
        String nombre = req.getParameter("nombre");
        String producto = req.getParameter("producto");
        String cantidadStr = req.getParameter("cantidad");
        String precioStr = req.getParameter("precio");

        try {
            // Convertir a números
            int cantidad = Integer.parseInt(cantidadStr);
            int precio = Integer.parseInt(precioStr);

            // Validar que sean positivos
            if (cantidad > 0 && precio > 0) {
                // Calcular total
                int total = cantidad * precio;

                // Calcular descuento (15% del TOTAL si cantidad > 10)
                int descuento = 0;
                if (cantidad > 10) {
                    descuento = (total * 15) / 100;
                }

                // Calcular total final
                int totalFinal = total - descuento;

                // CODIFICAR los parámetros para la URL
                String nombreEncoded = URLEncoder.encode(nombre, StandardCharsets.UTF_8);
                String productoEncoded = URLEncoder.encode(producto, StandardCharsets.UTF_8);

                // Redirigir con parámetros codificados
                resp.sendRedirect("bienvenida?nombre=" + nombreEncoded +
                        "&producto=" + productoEncoded +
                        "&cantidad=" + cantidad +
                        "&precio=" + precio +
                        "&total=" + total +
                        "&descuento=" + descuento +
                        "&totalFinal=" + totalFinal);

            } else {
                mostrarError(resp, "La cantidad y el precio deben ser números positivos");
            }

        } catch (NumberFormatException e) {
            mostrarError(resp, "Por favor ingrese números válidos");
        }
    }

    private void mostrarError(HttpServletResponse resp, String mensaje)
            throws IOException {
        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Error</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; text-align: center; margin: 50px; }");
        out.println(".error { background: #ffebee; color: #c62828; padding: 20px; ");
        out.println("border-radius: 10px; display: inline-block; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='error'>");
        out.println("<h1>❌ Error</h1>");
        out.println("<p>" + mensaje + "</p>");
        out.println("</div>");
        out.println("<br><br>");
        out.println("<a href='index.jsp'>⬅️ Volver al formulario</a>");
        out.println("</body>");
        out.println("</html>");
    }
}