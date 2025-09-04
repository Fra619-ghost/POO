package Ejercicio;

public class Ferreteria {
    static class Producto{
        String nombre;
        double precio;
        int cantidad;

        Producto(){
            String nombre = "";
            double precio = 0;
            int cantidad = 0;
        }

        Producto( String nombre, double precio){
            this.nombre = nombre;
            this.precio = precio;
        }

        Producto(String nombre, double precio, int cantidad){
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
        }

        public void mostrarInfo() {
            System.out.println("Producto: " + nombre);
            System.out.println("Precio: $" + precio);
            System.out.println("Stock: " + cantidad + " unidades");
            System.out.println("-----------------------------");
        }
    }





}
