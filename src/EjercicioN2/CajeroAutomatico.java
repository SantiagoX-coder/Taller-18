package EjercicioN2;

public class CajeroAutomatico implements Transferencia, Retiro {

    @Override
    public void transferir() {
        System.out.println("Cajero: realizando transferencia.");
    }

    @Override
    public void retirar() {
        System.out.println("Cajero: realizando retiro.");
    }
}
