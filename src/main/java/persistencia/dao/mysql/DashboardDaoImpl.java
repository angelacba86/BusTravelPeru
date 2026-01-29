package persistencia.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import dto.ResumenDashboard;
import persistencia.dao.DashboardDao; 
import persistencia.db.ConexionMysql;

public class DashboardDaoImpl implements DashboardDao { 

    @Override
    public ResumenDashboard obtenerResumen() {
        System.out.println("[DEBUG] 1. Iniciando DashboardDaoImpl..."); // <--- PRIMER MENSAJE
        
        ResumenDashboard resumen = new ResumenDashboard();
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cn = ConexionMysql.getConnection();
            System.out.println("[DEBUG] 2. Conexión obtenida: " + (cn != null));

            // Llamamos al SP
            String sql = "{ call sp_dashboard_resumen() }";
            cs = cn.prepareCall(sql);
            
            System.out.println("[DEBUG] 3. Ejecutando SP: " + sql);
            rs = cs.executeQuery();
            System.out.println("[DEBUG] 4. Query ejecutado. ¿Hay resultados? " + (rs != null));

            if (rs.next()) {
                System.out.println("[DEBUG] 5. ¡DATO ENCONTRADO!"); // <--- SI NO VES ESTO, EL SP DEVUELVE VACÍO
                
                double v = rs.getDouble("total_ventas");
                int b = rs.getInt("total_boletos");
                int u = rs.getInt("buses_activos");
                
                System.out.println("[DEBUG] Valor BD Ventas: " + v);
                System.out.println("[DEBUG] Valor BD Boletos: " + b);
                
                resumen.setTotalVentasDia(v);
                resumen.setBoletosVendidosDia(b);
                resumen.setBusesActivos(u);
            } else {
                System.err.println("[ERROR CRÍTICO] El ResultSet vino vacío (rs.next() es false).");
            }

        } catch (Exception e) {
            System.err.println("[ERROR CRÍTICO] Excepción en DAO:");
            e.printStackTrace(); // <--- ESTO ES VITAL VERLO
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            try { if(cs != null) cs.close(); } catch(Exception e) {}
            try { if(cn != null) cn.close(); } catch(Exception e) {}
        }
        
        return resumen;
    }
}