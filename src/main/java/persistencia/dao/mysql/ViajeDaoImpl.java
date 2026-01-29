package persistencia.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import dto.BoletoPDF;
import dto.Bus;
import dto.Ciudad;
import dto.Ruta;
import dto.Servicio_bus;
import dto.Terminal;
import dto.Viaje;
import persistencia.dao.ViajeDao;
import persistencia.db.ConexionMysql;

public class ViajeDaoImpl implements ViajeDao {

    @Override
    public List<Viaje> buscarViajes(int idOrigen, int idDestino, Date fecha) {
        List<Viaje> listaViaje = new ArrayList<>();
        Connection connection = null;
        CallableStatement statement = null;
        ResultSet respuesta = null;
        
        try {
            connection = ConexionMysql.getConnection();
            statement = connection.prepareCall("{ call sp_buscar_viajes(?,?,?)}");
            statement.setInt(1, idOrigen);
            statement.setInt(2, idDestino);
            statement.setDate(3, fecha);

            respuesta = statement.executeQuery();

            while(respuesta.next()) {
                Viaje v = new Viaje();
                
                v.setIdViaje(respuesta.getInt("id_viaje"));
                v.setFechaSalida(respuesta.getDate("fecha_salida"));
                v.setHoraSalida(respuesta.getTime("hora_salida"));
                v.setPrecio(respuesta.getDouble("precio"));
                v.setAsientosDisponibles(respuesta.getInt("asientos_disponibles"));

                // Llenar BUS
                Bus b = new Bus();
                Servicio_bus sb = new Servicio_bus();
                sb.setTipoBus(respuesta.getString("servicio"));
                b.setServicioBus(sb);
                v.setBus(b);
                
                // Llenar RUTA (Compleja + Auxiliar)
                Ruta r = new Ruta();
                r.setDuracion(respuesta.getTime("duracion_aprox"));
                
                // Origen
                Ciudad cOrigen = new Ciudad();
                cOrigen.setName(respuesta.getString("ciudad_origen"));
                Terminal tSalida = new Terminal();
                tSalida.setCiudad(cOrigen);
                r.setTerminalSalida(tSalida);

                // Destino
                Ciudad cDestino = new Ciudad();
                cDestino.setName(respuesta.getString("ciudad_destino"));
                Terminal tLlegada = new Terminal();
                tLlegada.setCiudad(cDestino);
                r.setTerminalLlegada(tLlegada);

                v.setRuta(r);
                
                // --- IMPORTANTE: Llenar también el campo auxiliar para evitar nulos en vistas mixtas ---
                String nombreRutaAux = respuesta.getString("ciudad_origen") + " - " + respuesta.getString("ciudad_destino");
                v.setNombreRuta(nombreRutaAux);

                listaViaje.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(respuesta != null) respuesta.close(); } catch(Exception e) {}
            try { if(statement != null) statement.close(); } catch(Exception e) {}
            try { if(connection != null) connection.close(); } catch(Exception e) {}
        }
        return listaViaje;
    }
    
    @Override
    public List<Integer> obtenerAsientosOcupados(int idViaje) {
        List<Integer> listaOcupados = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null; 
        ResultSet rs = null;

        try {
            connection = ConexionMysql.getConnection();
            String sql = "{ call sp_obtener_asientos_ocupados(?) }";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, idViaje);
            rs = statement.executeQuery();
            while (rs.next()) {
                listaOcupados.add(rs.getInt("nro_asiento"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            try { if(statement != null) statement.close(); } catch(Exception e) {}
            try { if(connection != null) connection.close(); } catch(Exception e) {}
        }
        return listaOcupados;
    }

    @Override
    public boolean registrarVenta(
            int idViaje, 
            int nroAsiento, 
            String emailContacto, 
            String telefonoContacto,
            String ruc, 
            String razonSocial, 
            String direccionFiscal,
            int idTipoDoc, 
            String dni, 
            String nombres, 
            String apellidos, 
            String nacionalidad,
            String fechaNacimiento, 
            String genero
    ) {
        Connection connection = null;
        CallableStatement statement = null;
        boolean exito = false;

        try {
            connection = ConexionMysql.getConnection();
            String sql = "{ call sp_registrar_venta(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?) }";
            statement = connection.prepareCall(sql);

            statement.setInt(1, idViaje);
            statement.setInt(2, nroAsiento);
            statement.setString(3, emailContacto);
            statement.setString(4, telefonoContacto);

            if (ruc != null && !ruc.isEmpty()) {
                statement.setString(5, ruc);
                statement.setString(6, razonSocial);
                statement.setString(7, direccionFiscal);
            } else {
                statement.setNull(5, Types.CHAR);
                statement.setNull(6, Types.VARCHAR);
                statement.setNull(7, Types.VARCHAR);
            }

            statement.setInt(8, idTipoDoc);
            statement.setString(9, dni);
            statement.setString(10, nombres);
            statement.setString(11, apellidos);
            statement.setString(12, nacionalidad);
            statement.setDate(13, Date.valueOf(fechaNacimiento)); 
            statement.setString(14, genero);

            statement.registerOutParameter(15, Types.INTEGER);
            statement.execute();

            if (statement.getInt(15) == 1) {
                exito = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(statement != null) statement.close(); } catch(Exception e) {}
            try { if(connection != null) connection.close(); } catch(Exception e) {}
        }

        return exito;
    }
    
    @Override
    public Viaje obtenerViajePorId(int idViaje) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        Viaje viaje = null;

        try {
            connection = ConexionMysql.getConnection();
            String sql = "SELECT * FROM viaje WHERE id_viaje = ?";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, idViaje);
            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                viaje = new Viaje();
                viaje.setIdViaje(resultSet.getInt("id_viaje"));
                viaje.setPrecio(resultSet.getDouble("precio"));
                // NOTA: Aquí podrías necesitar llenar más datos si este método se usa para pintar detalles
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(resultSet != null) resultSet.close(); } catch(Exception e) {}
            try { if(statement != null) statement.close(); } catch(Exception e) {}
            try { if(connection != null) connection.close(); } catch(Exception e) {}
        }
        return viaje;
    }

    @Override
    public List<BoletoPDF> obtenerUltimosBoletos(String email) {
        List<BoletoPDF> lista = new ArrayList<>(); 
        Connection connection = null;
        CallableStatement statement = null;
        ResultSet rs = null;

        try {
            connection = ConexionMysql.getConnection();
            String sql = "{ call sp_obtener_ultimo_boleto(?) }";
            statement = connection.prepareCall(sql);
            statement.setString(1, email);
            rs = statement.executeQuery();

            while (rs.next()) {
                BoletoPDF boleto = new BoletoPDF();
                boleto.origen = rs.getString("origen");
                boleto.destino = rs.getString("destino");
                boleto.fechaSalida = rs.getDate("fecha_salida");
                boleto.horaSalida = rs.getTime("hora_salida");
                boleto.precio = rs.getDouble("precio");
                boleto.empresaBus = rs.getString("marca") + " - " + rs.getString("tipo_bus");
                boleto.nombrePasajero = rs.getString("nombres") + " " + rs.getString("apellidos");
                boleto.dniPasajero = rs.getString("numero_documento");
                boleto.nroAsiento = rs.getInt("nro_asiento");
                boleto.nroBoleto = "TKT-" + rs.getInt("id_pago"); 
                lista.add(boleto); 
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            try { if(statement != null) statement.close(); } catch(Exception e) {}
            try { if(connection != null) connection.close(); } catch(Exception e) {}
        }
        return lista;
    }
    

    @Override
    public List<Viaje> listar() {
        List<Viaje> lista = new ArrayList<>();
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_listar_viajes_intranet()}");
            rs = cs.executeQuery();
            
            while (rs.next()) {
                Viaje v = new Viaje();
                v.setIdViaje(rs.getInt("id_viaje"));
                v.setPrecio(rs.getDouble("precio"));
                v.setAsientosDisponibles(rs.getInt("asientos_libres"));
                v.setFechaSalida(rs.getDate("fecha_salida"));
                v.setHoraSalida(rs.getTime("hora_salida"));

  
                Bus b = new Bus();
                b.setIdBus(rs.getInt("id_bus"));
                b.setPlaca(rs.getString("placa"));
                v.setBus(b);

                Ruta r = new Ruta();
                r.setIdRuta(rs.getInt("id_ruta"));
                v.setRuta(r);
                
                v.setNombreRuta(rs.getString("nombre_ruta")); 

                lista.add(v);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            try { if(cs != null) cs.close(); } catch(Exception e) {}
            try { if(cn != null) cn.close(); } catch(Exception e) {}
        }
        return lista;
    }

    @Override
    public void crear(Viaje v) {
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_crear_viaje(?,?,?,?,?)}");
            
            cs.setInt(1, v.getBus().getIdBus());
            cs.setInt(2, v.getRuta().getIdRuta());
            
            cs.setDate(3, v.getFechaSalida());
            cs.setTime(4, v.getHoraSalida());
            cs.setDouble(5, v.getPrecio());
            
            cs.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(cs != null) cs.close(); } catch(Exception e) {}
            try { if(cn != null) cn.close(); } catch(Exception e) {}
        }
    }
}
