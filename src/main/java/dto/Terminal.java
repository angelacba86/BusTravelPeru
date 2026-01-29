package dto;

public class Terminal {
	private int idTerminal;
	private Ciudad ciudad;
	private String nombreTerminal;
	private String dirTerminal;
	
	public Terminal() {
	}

	public Terminal(int idTerminal, Ciudad ciudad, String nombreTerminal, String dirTerminal) {
		this.idTerminal = idTerminal;
		this.ciudad = ciudad;
		this.nombreTerminal = nombreTerminal;
		this.dirTerminal = dirTerminal;
	}

	public int getIdTerminal() {
		return idTerminal;
	}

	public void setIdTerminal(int idTerminal) {
		this.idTerminal = idTerminal;
	}

	public Ciudad getCiudad() {
		return ciudad;
	}

	public void setCiudad(Ciudad ciudad) {
		this.ciudad = ciudad;
	}

	public String getNombreTerminal() {
		return nombreTerminal;
	}

	public void setNombreTerminal(String nombreTerminal) {
		this.nombreTerminal = nombreTerminal;
	}

	public String getDirTerminal() {
		return dirTerminal;
	}

	public void setDirTerminal(String dirTerminal) {
		this.dirTerminal = dirTerminal;
	}
	
	
}
