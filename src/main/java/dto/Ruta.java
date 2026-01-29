package dto;

import java.sql.Time;

public class Ruta {

		private int idRuta;
		private Terminal terminalSalida;
		private Terminal terminalLlegada;
		private Time duracion;
		private double distancia;
		
		public Ruta() {
		}

		public Ruta(int idRuta, Terminal terminalSalida, Terminal terminalLlegada, Time duracion, double distancia) {
			this.idRuta = idRuta;
			this.terminalSalida = terminalSalida;
			this.terminalLlegada = terminalLlegada;
			this.duracion = duracion;
			this.distancia = distancia;
		}

		public int getIdRuta() {
			return idRuta;
		}

		public void setIdRuta(int idRuta) {
			this.idRuta = idRuta;
		}

		public Terminal getTerminalSalida() {
			return terminalSalida;
		}

		public void setTerminalSalida(Terminal terminalSalida) {
			this.terminalSalida = terminalSalida;
		}

		public Terminal getTerminalLlegada() {
			return terminalLlegada;
		}

		public void setTerminalLlegada(Terminal terminalLlegada) {
			this.terminalLlegada = terminalLlegada;
		}

		public Time getDuracion() {
			return duracion;
		}

		public void setDuracion(Time duracion) {
			this.duracion = duracion;
		}

		public double getDistancia() {
			return distancia;
		}

		public void setDistancia(double distancia) {
			this.distancia = distancia;
		}
		
		
}
