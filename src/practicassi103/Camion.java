package practicassi103;

public class Camion extends VehiculoBase {

    private double capacidadToneladas;
    private boolean tieneRemolque;

    public Camion(String marca, String modelo, int anio, double capacidadToneladas, boolean tieneRemolque) {
        super(marca, modelo, anio);
        this.capacidadToneladas = capacidadToneladas;
        this.tieneRemolque = tieneRemolque;
    }

    public double getCapacidadToneladas() { return capacidadToneladas; }
    public void setCapacidadToneladas(double capacidadToneladas) { this.capacidadToneladas = capacidadToneladas; }

    public boolean isTieneRemolque() { return tieneRemolque; }
    public void setTieneRemolque(boolean tieneRemolque) { this.tieneRemolque = tieneRemolque; }

    @Override
    public String getInfo() {
        String remolque = tieneRemolque ? "Con remolque" : "Sin remolque";
        return "Camion - Marca: " + marca + ", Modelo: " + modelo + ", ANIO: " + anio +
               ", Capacidad de carga: " + capacidadToneladas + " toneladas, " + remolque +
               ", Estado: " + estado;
    }
}
