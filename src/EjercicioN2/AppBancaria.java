package EjercicioN2;

public class AppBancaria implements Transferencia, Retiro, PagoFactura {

    @Override
    public void transferir() {
        System.out.println("App: transferencia hecha.");
    }

    @Override
    public void retirar() {
        System.out.println("App: retiro procesado.");
    }

    @Override
    public void pagarFactura() {
        System.out.println("App: factura pagada.");
    }
}
