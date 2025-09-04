package Ejercicio;

public class Book {
    private String titulo;
    private Autor autor;

    public Book(String titulo, Autor autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }
    public Autor getAutor() {
        return autor;
    }

    public void mostrarInfo() {
        System.out.println("Libro: " + titulo);
        System.out.println("Autor: " + autor.getNombre());
        System.out.println("------------------------");
    }
}
