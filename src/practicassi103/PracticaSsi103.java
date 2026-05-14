package practicassi103;

public class PracticaSsi103 {

    public static void main(String[] args) {

        Vehiculo[] flota = new Vehiculo[5];
        flota[0] = new Auto("Toyota", "Corolla", 2020, 4, false);
        flota[1] = new Auto("Tesla", "Model 3", 2023, 4, true);
        flota[2] = new Camion("Volvo", "FH16", 2019, 20.5, true);
        flota[3] = new Camion("Mercedes", "Actros", 2021, 15.0, false);
        flota[4] = new Moto("Honda", "CBR600", 2022, 600, "Integral");

        // 1. Imprimir getInfo() de cada vehículo
        System.out.println("INFORMACION DE VEHICULOS ");
        for (Vehiculo v : flota) {
            System.out.println(v.getInfo());
        }

        // 2. Llamar arrancar() en todos
        System.out.println("\n ARRANCANDO VEHICULOS");
        for (Vehiculo v : flota) {
            v.arrancar();
        }

        // 3. Usar instanceof para identificar Mantenible y llamar realizarMantenimiento()
        System.out.println("\n REALIZANDO MANTENIMIENTO ");
        for (Vehiculo v : flota) {
            if (v instanceof Mantenible) {
                ((Mantenible) v).realizarMantenimiento();
            }
        }

        // 4. Contar cuántos vehículos hay de cada tipo
        int totalAutos = 0;
        int totalCamiones = 0;
        int totalMotos = 0;

        for (Vehiculo v : flota) {
            if (v instanceof Auto) {
                totalAutos++;
            } else if (v instanceof Camion) {
                totalCamiones++;
            } else if (v instanceof Moto) {
                totalMotos++;
            }
        }

        System.out.println("\n CONTEO POR TIPO ");
        System.out.println("Autos: " + totalAutos);
        System.out.println("Camiones: " + totalCamiones);
        System.out.println("Motos: " + totalMotos);
    }
}
