package practicassi103;

public abstract class VehiculoBase implements Vehiculo, Mantenible {

    protected String marca;
    protected String modelo;
    protected int anio;
    protected String estado;

    public VehiculoBase(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.estado = "OPERATIVO";
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    @Override
    public void arrancar() {
        System.out.println(marca + " " + modelo + " ha arrancado.");
    }

    @Override
    public void detener() {
        System.out.println(marca + " " + modelo + " se ha detenido.");
    }

    @Override
    public void realizarMantenimiento() {
        this.estado = "EN_MANTENIMIENTO";
        System.out.println(marca + " " + modelo + " esta en mantenimiento.");
    }

    @Override
    public String getEstado() {
        return estado;
    }

    @Override
    public abstract String getInfo();
}
