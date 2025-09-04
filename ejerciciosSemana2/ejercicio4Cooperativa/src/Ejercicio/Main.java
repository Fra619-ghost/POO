package Ejercicio;

public class Main {
    public static void main(String[] args) {

        Bus bus1 = new Bus("P1234", 40);
        Bus bus2 = new Bus("P54689", 35);
        Bus bus3 = new Bus("P7845", 50);

        //Crear corporativa
        Cooperative coop = new Cooperative(" Trasnportes del norte");

        coop.addBus(bus1);
        System.out.println("==========================================");
        coop.addBus(bus2);
        System.out.println("==========================================");
        coop.addBus(bus3);

        coop.mostrarInfo();
        // Mostrar que los buses existen aunque eliminemos la cooperativa
        coop = null; // eliminamos referencia a la cooperativa
        System.out.println("Buses después de eliminar la cooperativa:");
        bus1.mostrarInfo();
        System.out.println("==========================================");
        bus2.mostrarInfo();
        System.out.println("==========================================");
        bus3.mostrarInfo();







    }
}
