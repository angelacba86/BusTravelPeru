package persistencia.dao;

import java.sql.Date;
import java.util.List;

import dto.Terminal;
import dto.Viaje;

public interface ViajeDao {

	
		public List<Viaje> buscarViajes(int idOrigen, int idDestino, Date fecha);
		public List<Integer> obtenerAsientosOcupados(int idViaje);
		public boolean registrarVenta(
		        //viaje y asiento
				int idViaje, 
		        int nroAsiento, 
		        //contacto
		        String emailContacto, 
		        String telefonoContacto,
		        //facturacion
		        String ruc, 
		        String razonSocial, 
		        String direccionFiscal,
		        //datos pasajeros
		        int idTipoDoc, 
		        String dni, 
		        String nombres, 
		        String apellidos, 
		        String nacionalidad,
		        String fechaNacimiento, // como String "2000-01-01"
		        String genero          // como "M" o "F"
		      
		    );
		public Viaje obtenerViajePorId(int idViaje);
		public java.util.List<dto.BoletoPDF> obtenerUltimosBoletos(String email);
		public List<Viaje> listar();
	    
	    public void crear(Viaje v);
}
