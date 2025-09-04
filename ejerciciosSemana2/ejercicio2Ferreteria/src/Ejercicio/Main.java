package Ejercicio;


public class Main {
    public static void main(String[] args) {
        Ferreteria.Producto producto = new Ferreteria.Producto();
        Ferreteria.Producto producto2 = new Ferreteria.Producto("Tubo PVC Sch40", 150.75);
        Ferreteria.Producto producto3 = new Ferreteria.Producto("Cemento gris", 230.50, 40);

        producto.mostrarInfo();
        producto2.mostrarInfo();
        producto3.mostrarInfo();



    }
}
