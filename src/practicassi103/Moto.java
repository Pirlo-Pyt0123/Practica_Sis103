package practicassi103;

public class Moto extends VehiculoBase {

    private int cilindrada;
    private String tipoCasco;

    public Moto(String marca, String modelo, int anio, int cilindrada, String tipoCasco) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
        this.tipoCasco = tipoCasco;
    }

    public int getCilindrada() { return cilindrada; }
    public void setCilindrada(int cilindrada) { this.cilindrada = cilindrada; }

    public String getTipoCasco() { return tipoCasco; }
    public void setTipoCasco(String tipoCasco) { this.tipoCasco = tipoCasco; }

    @Override
    public String getInfo() {
        return "Moto - Marca: " + marca + ", Modelo: " + modelo + ", ANIO: " + anio +
               ", Cilindrada: " + cilindrada + "cc, Casco recomendado: " + tipoCasco +
               ", Estado: " + estado;
    }
}
