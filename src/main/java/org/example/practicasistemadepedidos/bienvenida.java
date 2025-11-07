package org.example.practicasistemadepedidos;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/bienvenida")
public class bienvenida extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // IMPORTANTE: Configurar encoding
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");

        // Capturar parámetros (ya vienen decodificados automáticamente)
        String nombre = req.getParameter("nombre");
        String producto = req.getParameter("producto");
        String cantidadStr = req.getParameter("cantidad");
        String precioStr = req.getParameter("precio");
        String totalStr = req.getParameter("total");
        String descuentoStr = req.getParameter("descuento");
        String totalFinalStr = req.getParameter("totalFinal");

        PrintWriter out = resp.getWriter();

        try {
            // Convertir a números
            int cantidad = Integer.parseInt(cantidadStr);
            int precio = Integer.parseInt(precioStr);
            int total = Integer.parseInt(totalStr);
            int descuento = Integer.parseInt(descuentoStr);
            int totalFinal = Integer.parseInt(totalFinalStr);

            // Generar ticket
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Ticket de Compra</title>");
            out.println("<style>");
            out.println("body { font-family: 'Courier New', monospace; background: #f5f5f5; ");
            out.println("padding: 20px; display: flex; justify-content: center; min-height: 100vh; align-items: center; }");
            out.println(".ticket { background: white; width: 450px; padding: 40px; ");
            out.println("border: 3px dashed #333; border-radius: 15px; box-shadow: 0 15px 40px rgba(0,0,0,0.2); }");
            out.println(".header { text-align: center; border-bottom: 3px solid #333; ");
            out.println("padding-bottom: 20px; margin-bottom: 25px; }");
            out.println(".header h1 { font-size: 28px; margin: 0; }");
            out.println(".header p { margin: 5px 0 0 0; color: #666; }");
            out.println(".row { display: flex; justify-content: space-between; margin: 12px 0; font-size: 15px; }");
            out.println(".row strong { color: #333; }");
            out.println(".divider { border-top: 2px dashed #999; margin: 20px 0; }");
            out.println(".totales { margin-top: 25px; padding-top: 20px; border-top: 3px solid #333; }");
            out.println(".total-row { display: flex; justify-content: space-between; font-size: 24px; ");
            out.println("font-weight: bold; margin-top: 15px; color: #2c3e50; }");
            out.println(".descuento { color: #27ae60; font-weight: bold; }");
            out.println(".ahorro { background: #d4edda; color: #155724; padding: 15px; ");
            out.println("border-radius: 8px; text-align: center; margin-top: 20px; font-weight: bold; }");
            out.println(".footer { text-align: center; margin-top: 25px; padding-top: 20px; ");
            out.println("border-top: 3px solid #333; color: #666; font-size: 13px; }");
            out.println("a { display: block; text-align: center; margin-top: 25px; padding: 15px; ");
            out.println("background: #667eea; color: white; text-decoration: none; border-radius: 8px; ");
            out.println("font-family: Arial; font-weight: bold; transition: all 0.3s; }");
            out.println("a:hover { background: #764ba2; transform: translateY(-2px); }");
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");
            out.println("<div class='ticket'>");

            // Header
            out.println("<div class='header'>");
            out.println("<h1>🧾 TICKET DE COMPRA</h1>");
            out.println("<p>Gracias por tu preferencia</p>");
            out.println("</div>");

            // Datos del cliente
            out.println("<div class='row'><strong>👤 Cliente:</strong> <span>" + nombre + "</span></div>");
            out.println("<div class='row'><strong>📦 Producto:</strong> <span>" + producto + "</span></div>");
            out.println("<div class='row'><strong>🔢 Cantidad:</strong> <span>" + cantidad + " unidades</span></div>");
            out.println("<div class='row'><strong>💵 Precio unitario:</strong> <span>$" + precio + "</span></div>");

            out.println("<div class='divider'></div>");

            // Cálculos
            out.println("<div class='totales'>");
            out.println("<div class='row'><span>Subtotal:</span> <span>$" + total + "</span></div>");

            if (descuento > 0) {
                out.println("<div class='row descuento'>");
                out.println("<span>Descuento (15%):</span> <span>-$" + descuento + "</span>");
                out.println("</div>");
            }

            out.println("<div class='total-row'>");
            out.println("<span>TOTAL:</span> <span>$" + totalFinal + "</span>");
            out.println("</div>");
            out.println("</div>");

            if (descuento > 0) {
                out.println("<div class='ahorro'>");
                out.println("🎉 ¡Felicidades! Ahorraste $" + descuento);
                out.println("</div>");
            }

            out.println("<div class='footer'>");
            out.println("<p>✨ Este ticket es válido como comprobante ✨</p>");
            out.println("</div>");

            out.println("<a href='index.jsp'>🛒 Realizar otro pedido</a>");

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");

        } catch (NumberFormatException | NullPointerException e) {
            out.println("<!DOCTYPE html>");
            out.println("<html><head><meta charset='UTF-8'><title>Error</title></head>");
            out.println("<body style='text-align: center; margin: 50px;'>");
            out.println("<h1>❌ Error al procesar el pedido</h1>");
            out.println("<p>Hubo un problema con los parámetros recibidos</p>");
            out.println("<a href='index.jsp' style='color: #667eea;'>Volver al inicio</a>");
            out.println("</body></html>");
        }
    }
}
