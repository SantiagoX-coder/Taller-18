package EjercicioN3;

public class Camion implements Conducible, TransporteMercancia {

    @Override
    public void conducir() {
        System.out.println("El camión está en marcha.");
    }

    @Override
    public void cargarMercancia() {
        System.out.println("El camión está cargando mercancía.");
    }
}
