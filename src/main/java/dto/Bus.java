package dto;

public class Bus {
	private int idBus;
	private Servicio_bus servicioBus;
	private String marca;
	private String placa;
	
	public Bus() {
	}

	public Bus(int idBus, Servicio_bus servicioBus, String marca, String placa) {
		this.idBus = idBus;
		this.servicioBus = servicioBus;
		this.marca = marca;
		this.placa = placa;
	}

	public int getIdBus() {
		return idBus;
	}

	public void setIdBus(int idBus) {
		this.idBus = idBus;
	}

	public Servicio_bus getServicioBus() {
		return servicioBus;
	}

	public void setServicioBus(Servicio_bus servicioBus) {
		this.servicioBus = servicioBus;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}
	
	
}
