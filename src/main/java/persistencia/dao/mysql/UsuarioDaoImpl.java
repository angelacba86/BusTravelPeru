package persistencia.dao.mysql;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;

import dto.Usuario;
import persistencia.dao.UsuarioDao;
import persistencia.db.ConexionMysql; 

public class UsuarioDaoImpl implements UsuarioDao {

    @Override
    public Usuario login(String username, String password) {
        Usuario usuario = null;
        Connection cn = null;
        CallableStatement cs = null;
        ResultSet rs = null;

        try {
            cn = ConexionMysql.getConnection();
            
            String sql = "{ call sp_validar_usuario_intranet(?, ?) }";

            cs = cn.prepareCall(sql);
            cs.setString(1, username);
            cs.setString(2, password);

            rs = cs.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombres(rs.getString("nombres"));
                usuario.setApellidos(rs.getString("apellidos"));
                usuario.setUsername(rs.getString("username"));
                usuario.setIdRol(rs.getInt("id_rol"));
                usuario.setNombreRol(rs.getString("nombre_rol"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConexionMysql.close(rs);
            ConexionMysql.close(cs);
            ConexionMysql.close(cn);
        }

        return usuario;
    }
}