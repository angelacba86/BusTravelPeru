package dto;

public class ResumenDashboard {

    private double totalVentasDia;
    private int boletosVendidosDia;
    private int busesActivos;


    public ResumenDashboard() {
    }


    public double getTotalVentasDia() {
        return totalVentasDia;
    }

    public void setTotalVentasDia(double totalVentasDia) {
        this.totalVentasDia = totalVentasDia;
    }

    public int getBoletosVendidosDia() {
        return boletosVendidosDia;
    }

    public void setBoletosVendidosDia(int boletosVendidosDia) {
        this.boletosVendidosDia = boletosVendidosDia;
    }

    public int getBusesActivos() {
        return busesActivos;
    }

    public void setBusesActivos(int busesActivos) {
        this.busesActivos = busesActivos;
    }
}