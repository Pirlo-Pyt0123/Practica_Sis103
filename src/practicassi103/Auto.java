package practicassi103;

public class Auto extends VehiculoBase {

    private int numeroPuertas;
    private boolean esElectrico;

    public Auto(String marca, String modelo, int anio, int numeroPuertas, boolean esElectrico) {
        super(marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
        this.esElectrico = esElectrico;
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }

    public boolean isEsElectrico() { return esElectrico; }
    public void setEsElectrico(boolean esElectrico) { this.esElectrico = esElectrico; }

    @Override
    public String getInfo() {
        String tipoMotor = esElectrico ? "Electrico" : "A combustion";
        return "Auto - Marca: " + marca + ", Modelo: " + modelo + ", ANIO: " + anio +
               ", Puertas: " + numeroPuertas + ", Tipo de motor: " + tipoMotor +
               ", Estado: " + estado;
    }
}
