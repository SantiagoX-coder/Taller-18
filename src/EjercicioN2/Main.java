package EjercicioN2;

public class Main {
    public static void main(String[] args) {

        CajeroAutomatico cajero = new CajeroAutomatico();
        cajero.transferir();
        cajero.retirar();

        AppBancaria app = new AppBancaria();
        app.transferir();
        app.retirar();
        app.pagarFactura();

    }
}
