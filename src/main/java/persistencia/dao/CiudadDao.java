package persistencia.dao;

import java.util.List;

import dto.Ciudad;

public interface CiudadDao {
	
	public boolean insertar(Ciudad ciudad);
    public List<Ciudad> listar();
    public Ciudad buscarPorId(int idCiudad);
    public boolean eliminar(int idCiudad);
}
