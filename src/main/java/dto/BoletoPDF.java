package dto;
import java.sql.Date;
import java.sql.Time;

public class BoletoPDF {
    // Datos del Viaje
    public String origen;
    public String destino;
    public Date fechaSalida;
    public Time horaSalida;
    public double precio;
    public String empresaBus; 
    
    // Datos del Pasajero
    public String nombrePasajero;
    public String dniPasajero;
    public int nroAsiento;
    
    // Datos de Venta
    public String nroBoleto; 
}