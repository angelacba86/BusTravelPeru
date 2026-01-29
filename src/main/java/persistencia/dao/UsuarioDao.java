package persistencia.dao;

import dto.Usuario;

public interface UsuarioDao {
    public Usuario login(String username, String password);
}