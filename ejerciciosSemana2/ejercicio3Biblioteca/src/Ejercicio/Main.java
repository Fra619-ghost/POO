package Ejercicio;

public class Main {
    public static void main(String[] args) {
        // Crear autores
        Autor rubenDario = new Autor(" Rubén Darío");
        Autor giocondaBelli = new Autor(" Gioconda Belli");

        // Crear libros asociados a los autores

        Book libro1 = new Book("Azul", rubenDario);
        Book libro2 = new Book(" La mujer habitada", giocondaBelli);


        libro1.mostrarInfo();
        libro2.mostrarInfo();



    }
}
