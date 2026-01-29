package dto;

public class Usuario {
	private int idUsuario;
	private String nombres;
	private String apellidos;
	private String username;
	private String password;
	private int idRol; // 1=Admin, 2=Vendedor
	private String nombreRol;

	public Usuario() {

	}

	public Usuario(int idUsuario, String nombres, String username, String password, int idRol, String nombreRol) {
		this.idUsuario = idUsuario;
		this.nombres = nombres;
		this.username = username;
		this.password = password;
		this.idRol = idRol;
		this.nombreRol = nombreRol;
	}

	public int getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(int idUsuario) {
		this.idUsuario = idUsuario;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getIdRol() {
		return idRol;
	}

	public void setIdRol(int idRol) {
		this.idRol = idRol;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}

}