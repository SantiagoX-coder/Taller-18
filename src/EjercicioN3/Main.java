package EjercicioN3;

public class Main {
    public static void main(String[] args) {

        Auto auto = new Auto();
        auto.conducir();

        Camion camion = new Camion();
        camion.conducir();
        camion.cargarMercancia();
    }
}

