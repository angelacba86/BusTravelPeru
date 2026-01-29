package persistencia.dao.mysql;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dto.Bus;
import dto.Servicio_bus; 
import persistencia.dao.BusDao;
import persistencia.db.ConexionMysql;

public class BusDaoImpl implements BusDao {

    @Override
    public List<Bus> listar() {
        List<Bus> lista = new ArrayList<>();
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_listar_buses()}");
            rs = cs.executeQuery();

            while (rs.next()) {
                Bus b = new Bus();
                b.setIdBus(rs.getInt("id_bus"));
                b.setPlaca(rs.getString("placa"));
                b.setMarca(rs.getString("marca"));
                
                Servicio_bus sb = new Servicio_bus();
                sb.setIdServicio_bus(rs.getInt("id_servicio_bus")); 
                sb.setTipoBus(rs.getString("nombre_servicio"));
                
                b.setServicioBus(sb);
                
                lista.add(b);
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
    public void crear(Bus b) {
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_crear_bus(?,?,?)}");
            cs.setString(1, b.getPlaca());
            cs.setString(2, b.getMarca());
            cs.setInt(3, b.getServicioBus().getIdServicio_bus());
            cs.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(cs, cn);
        }
    }

    @Override
    public void actualizar(Bus b) {
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_actualizar_bus(?,?,?,?)}");
            cs.setInt(1, b.getIdBus());
            cs.setString(2, b.getPlaca());
            cs.setString(3, b.getMarca());
            cs.setInt(4, b.getServicioBus().getIdServicio_bus());
            cs.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(cs, cn);
        }
    }

    @Override
    public void eliminar(int id) {
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_eliminar_bus(?)}");
            cs.setInt(1, id);
            cs.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            close(cs, cn);
        }
    }

    @Override
    public Bus buscar(int id) {
        Bus b = null;
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        try {
            cn = ConexionMysql.getConnection();
            cs = cn.prepareCall("{call sp_buscar_bus(?)}");
            cs.setInt(1, id);
            rs = cs.executeQuery();
            if(rs.next()) {
                b = new Bus();
                b.setIdBus(rs.getInt("id_bus"));
                b.setPlaca(rs.getString("placa"));
                b.setMarca(rs.getString("marca"));
                
                Servicio_bus sb = new Servicio_bus();
                sb.setIdServicio_bus(rs.getInt("id_servicio_bus"));
                b.setServicioBus(sb);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            close(cs, cn);
        }
        return b;
    }
    
    private void close(Statement s, Connection c) {
        try { if(s != null) s.close(); } catch(Exception e) {}
        try { if(c != null) c.close(); } catch(Exception e) {}
    }
}