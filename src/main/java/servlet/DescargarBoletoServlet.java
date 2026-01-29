package servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.awt.Color;
import java.io.File;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Element;
import com.lowagie.text.Image;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import persistencia.DAOFactory;
import persistencia.dao.ViajeDao;
import dto.BoletoPDF;

@WebServlet("/descargarBoleto")
public class DescargarBoletoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        
        DAOFactory factory = DAOFactory.getDaoFactory(DAOFactory.DB_MYSQL);
        ViajeDao dao = factory.getViajeDao();
        
        List<BoletoPDF> listaBoletos = dao.obtenerUltimosBoletos(email);

        if (listaBoletos == null || listaBoletos.isEmpty()) {
            response.sendRedirect("error_compra.jsp");
            return;
        }

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=boletos_viaje.pdf");

        // formatear fecha
        SimpleDateFormat sdfFecha = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfHora = new SimpleDateFormat("HH:mm");
        SimpleDateFormat sdfFechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        try {
            Document documento = new Document();
            PdfWriter.getInstance(documento, response.getOutputStream());
            documento.open();

            // colores
            Color colorPrimario = Color.decode("#01477B");   
            Color colorSecundario = Color.decode("#0056b3"); 
            Color colorTexto = Color.decode("#333333");      
            Color colorGris = Color.decode("#777777");       
            Color colorAsiento = Color.decode("#01477B");   

            // fuentes
            Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, colorPrimario);
            Font cuerpoFont = FontFactory.getFont(FontFactory.HELVETICA, 11, colorTexto);
            Font negrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, colorTexto);
            Font asientoFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, colorAsiento);
            Font footerFont = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 9, colorGris);
            Font precioFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, colorSecundario);


            for (BoletoPDF boleto : listaBoletos) {
                
                if (boleto != listaBoletos.get(0)) {
                    documento.newPage(); 
                }

                try {
                    String rutaImagen = getServletContext().getRealPath("/img/logo.png");
                    File archivoImagen = new File(rutaImagen);
                    if (archivoImagen.exists()) {
                        Image logo = Image.getInstance(rutaImagen);
                        logo.scaleToFit(150, 120);
                        logo.setAlignment(Element.ALIGN_CENTER);
                        documento.add(logo);
                    }
                } catch (Exception e) { }
                documento.add(new Paragraph(" "));

                // === C. CONTENIDO DEL BOLETO INDIVIDUAL ===
                Paragraph titulo = new Paragraph("CONSTANCIA DE VIAJE", tituloFont);
                titulo.setAlignment(Element.ALIGN_CENTER);
                documento.add(titulo);
                documento.add(new Paragraph(" ")); 

                documento.add(new Paragraph("Nro Boleto: " + boleto.nroBoleto, negrita));
                documento.add(new Paragraph("Fecha de Emisión: " + sdfFechaHora.format(new java.util.Date()), cuerpoFont));
                
                Paragraph linea = new Paragraph("______________________________________________________________________________");
                linea.getFont().setColor(colorGris);
                documento.add(linea);
                documento.add(new Paragraph(" "));

                documento.add(new Paragraph("DATOS DEL PASAJERO", negrita));
                documento.add(new Paragraph("Nombre: " + boleto.nombrePasajero, cuerpoFont));
                documento.add(new Paragraph("Documento: " + boleto.dniPasajero, cuerpoFont));
                documento.add(new Paragraph(" ")); 


                documento.add(new Paragraph("DETALLES DEL ITINERARIO", negrita));
                documento.add(new Paragraph("Origen: " + boleto.origen, cuerpoFont));
                documento.add(new Paragraph("Destino: " + boleto.destino, cuerpoFont));
                
                String fSalida = (boleto.fechaSalida != null) ? sdfFecha.format(boleto.fechaSalida) : "--/--/----";
                String hSalida = (boleto.horaSalida != null) ? sdfHora.format(boleto.horaSalida) : "--:--";
                
                documento.add(new Paragraph("Fecha Salida: " + fSalida, cuerpoFont));
                documento.add(new Paragraph("Hora Salida: " + hSalida, cuerpoFont));
                documento.add(new Paragraph("Servicio: " + boleto.empresaBus, cuerpoFont));
                
                documento.add(new Paragraph(" "));
                

                documento.add(new Paragraph("Asiento Nro: " + boleto.nroAsiento, asientoFont));
                
                documento.add(new Paragraph(" "));
                documento.add(new Paragraph("Total Pagado: S/ " + String.format("%.2f", boleto.precio), precioFont));

                documento.add(new Paragraph(" "));
                documento.add(new Paragraph(" "));
                
                linea.getFont().setColor(colorGris);
                documento.add(linea);
                documento.add(new Paragraph(" "));
                Paragraph footer = new Paragraph("Debe presentarse 30 minutos antes de la partida.\nGracias por viajar con BusTravel Perú.", footerFont);
                footer.setAlignment(Element.ALIGN_CENTER);
                documento.add(footer);
            }

            documento.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}