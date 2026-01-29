package dto;

import java.sql.Date;
import java.sql.Time;

public class Viaje {
	private int idViaje;
	private Bus bus;
	private Ruta ruta;
	private Date fechaSalida;
	private Date fechaLlegada;
	private Time horaLlegada;
	private Time horaSalida;
	private double precio;
	private int asientosDisponibles;
	private String nombreRuta;
	
	
	public Viaje() {
	}


	public Viaje(int idViaje, Bus bus, Ruta ruta, Date fechaSalida, Date fechaLlegada, Time horaLlegada,
			Time horaSalida, double precio, int asientosDisponibles) {
		this.idViaje = idViaje;
		this.bus = bus;
		this.ruta = ruta;
		this.fechaSalida = fechaSalida;
		this.fechaLlegada = fechaLlegada;
		this.horaLlegada = horaLlegada;
		this.horaSalida = horaSalida;
		this.precio = precio;
		this.asientosDisponibles = asientosDisponibles;
	}


	public int getIdViaje() {
		return idViaje;
	}


	public void setIdViaje(int idViaje) {
		this.idViaje = idViaje;
	}


	public Bus getBus() {
		return bus;
	}


	public void setBus(Bus bus) {
		this.bus = bus;
	}


	public Ruta getRuta() {
		return ruta;
	}


	public void setRuta(Ruta ruta) {
		this.ruta = ruta;
	}


	public Date getFechaSalida() {
		return fechaSalida;
	}


	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}


	public Date getFechaLlegada() {
		return fechaLlegada;
	}


	public void setFechaLlegada(Date fechaLlegada) {
		this.fechaLlegada = fechaLlegada;
	}


	public Time getHoraLlegada() {
		return horaLlegada;
	}


	public void setHoraLlegada(Time horaLlegada) {
		this.horaLlegada = horaLlegada;
	}


	public Time getHoraSalida() {
		return horaSalida;
	}


	public void setHoraSalida(Time horaSalida) {
		this.horaSalida = horaSalida;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}


	public int getAsientosDisponibles() {
		return asientosDisponibles;
	}


	public void setAsientosDisponibles(int asientosDisponibles) {
		this.asientosDisponibles = asientosDisponibles;
	}

	public String getNombreRuta() { return nombreRuta; }
	
    public void setNombreRuta(String nombreRuta) { this.nombreRuta = nombreRuta; }

}
