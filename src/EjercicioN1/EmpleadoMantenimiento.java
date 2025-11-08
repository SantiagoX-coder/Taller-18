package EjercicioN1;

public class EmpleadoMantenimiento implements  Mantenimiento, Reparacion {
    @Override
    public void revisionar() {
        System.out.println("El empleado de mantenimiento está realizando una revisión.");

    }

    @Override
    public void reparar() {
        System.out.println("El empleado de mantenimiento está realizando una reparación.");
    }
}