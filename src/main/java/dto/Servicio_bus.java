package dto;

public class Servicio_bus {
	private int idServicio_bus;
	private String tipoBus;
	
	public Servicio_bus() {
	}
	
	public Servicio_bus(int idServicio_bus, String tipoBus) {
		this.idServicio_bus = idServicio_bus;
		this.tipoBus = tipoBus;
	}
	public int getIdServicio_bus() {
		return idServicio_bus;
	}
	public void setIdServicio_bus(int idServicio_bus) {
		this.idServicio_bus = idServicio_bus;
	}
	public String getTipoBus() {
		return tipoBus;
	}
	public void setTipoBus(String tipoBus) {
		this.tipoBus = tipoBus;
	}
	
	
}
