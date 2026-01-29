package dto;

public class Ciudad {
	private int idCiudad;
	private String name;
	
	public Ciudad() {
	}

	public Ciudad(int idCiudad, String name) {
		this.idCiudad = idCiudad;
		this.name = name;
	}

	public int getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(int idCiudad) {
		this.idCiudad = idCiudad;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

}
