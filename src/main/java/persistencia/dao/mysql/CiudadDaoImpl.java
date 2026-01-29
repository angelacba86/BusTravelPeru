package persistencia.dao.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import dto.Ciudad;
import persistencia.dao.CiudadDao;
import persistencia.db.ConexionMysql;

public class CiudadDaoImpl implements CiudadDao {

	@Override
	public boolean insertar(Ciudad ciudad) {
		// TODO Auto-generated method stub
		boolean respuesta= false;
		Connection connection= null;
		CallableStatement statement= null;
		try {
			connection= ConexionMysql.getConnection();
			statement= connection.prepareCall("{ call sp_insertar_ciudad(?)}");
			statement.setString(1,ciudad.getName());
			
			respuesta= statement.execute();
			

		}catch(Exception e) {
			e.printStackTrace(System.err);
		}finally {
			ConexionMysql.close(statement);
			ConexionMysql.close(connection);
		}
		return respuesta;
	}

	@Override
	public List<Ciudad> listar() {
		// TODO Auto-generated method stub
		List<Ciudad> lstCiudad= new ArrayList<Ciudad>();
		Connection connection= null;
		CallableStatement statement= null;
		
		try {
			connection= ConexionMysql.getConnection();
			statement= connection.prepareCall("{call sp_listar_ciudad()}");
			
			ResultSet rs= statement.executeQuery();
			while(rs.next()) {
				Ciudad ciudad= new Ciudad();
				ciudad.setIdCiudad(rs.getInt("id_ciudad"));
				ciudad.setName(rs.getString("nombre"));
				lstCiudad.add(ciudad);
			}
		}catch(Exception e){
			e.printStackTrace(System.err);
		}finally {
			ConexionMysql.close(statement);
			ConexionMysql.close(connection);
		}
		return lstCiudad;
	}

	@Override
	public Ciudad buscarPorId(int idCiudad) {
		// TODO Auto-generated method stub
		Ciudad ciudad= null;
		Connection connection= null;
		CallableStatement statement= null;
		
		try {
			
			connection = ConexionMysql.getConnection();
			statement = connection.prepareCall("{ call sp_buscar_ciudad(?)}");
			statement.setInt(1, idCiudad);
			
			ResultSet rs= statement.executeQuery();
			if(rs.next()) {
				ciudad= new Ciudad();
				ciudad.setIdCiudad(rs.getInt("id_ciudad"));
				ciudad.setName(rs.getString("nombre"));
			}
		}catch(Exception e) {
			e.printStackTrace(System.err);
		}finally {
			ConexionMysql.close(statement);
			ConexionMysql.close(connection);
		}
		return ciudad;
	}
	@Override
	public boolean eliminar(int idCiudad) {
		boolean exito= false;
		Connection connection= null;
		CallableStatement statement= null;
		
		try {
			connection= ConexionMysql.getConnection();
			statement= connection.prepareCall("{call sp_eliminar_ciudad(?)}");
			statement.setInt(1, idCiudad);
			
			int filas= statement.executeUpdate();
			if(filas>0) {
				exito=true;
			}
		}catch(Exception e) {
			System.err.println("Error al eliminar " + e.getMessage());
		}finally {
			ConexionMysql.close(statement);
			ConexionMysql.close(connection);
			
		}
		return exito;
	}

}
