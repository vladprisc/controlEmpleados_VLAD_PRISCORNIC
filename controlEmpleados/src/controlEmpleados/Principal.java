package controlEmpleados;


public class Principal {

    public static void main(String[] args) {

        Empleado empleado1 = new Empleado(1, "Ane", "Desarrollo", 24000);
        Empleado empleado2 = new Empleado(2, "Iker", "Administracion", 22000);
        Empleado empleado3 = new Empleado(3, "Nora", "Sistemas", 26000);

        System.out.println("=== CONTROL DE EMPLEADOS ===");
        System.out.println();

        empleado1.mostrarInformacion();
        System.out.println("----------------------------");

        empleado2.mostrarInformacion();
        System.out.println("----------------------------");

        empleado3.mostrarInformacion();
    }
}
