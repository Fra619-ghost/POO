import java.util.Scanner;

class Libro{
    String titulo;
    String autor;
    int numPaginas;
    String descripción;
    Libro(String titulo, String autor, int numPaginas, String descripción){
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.descripción = descripción;
    }



    void datosLibro(){
        Scanner sc = new Scanner(System.in);

        System.out.println(" ======= Datos Libro =======");
        System.out.println(" Ingresa el titulo del libro a registrar: ");
        this.titulo = sc.nextLine();
        System.out.println(" Ingresa el autor del libro a registrar: ");
        this.autor = sc.nextLine();
        System.out.println(" Ingresa el numero de paginas del libro a registrar: ");
        this.numPaginas = sc.nextInt();
        System.out.println(" Datos de libro guardado");
        sc.nextLine();

        //this es una referencia al objeto actual de la clase.
        // Sirve para diferenciar entre atributos de la clase y variables locales.
        // String titulo = sc.nextLine(); VARIABLE LOCAL
        //this.titulo = sc.nextLine(); referencia del objeto

    }




    void descripcionLibro(){
        Scanner sc = new Scanner(System.in);

        String Descripcion;
        System.out.println(" ========== Descripción =========");
        System.out.println( " Ingresa la descripcion del libro anteriormente ingresado");
        Descripcion = sc.nextLine();
        System.out.println(" Descripción guardada!!");



    }

    void mostrarInfoLibro(){
       System.out.println(" ========== Mostrar Info =========");
       System.out.println(" Titulo:" + this.titulo);
        System.out.println(" Autor:" +  this.autor);
        System.out.println(" Número de paginas: " + this.numPaginas);

        System.out.println(" ========== Descripción ========= ");
        System.out.println(" Descripcion del libro:  " + this.descripción);

    }


    void procedimiento() {
        Scanner sc = new Scanner(System.in);
        String op2;

        do {
            datosLibro();
            descripcionLibro();
            mostrarInfoLibro();
            System.out.println(" Deseas continuar? s/n");
            op2 = sc.nextLine();
        } while (op2.equalsIgnoreCase("s"));
        System.out.println(" Gracias por usar el programa ");

    }
}


public class Principal {

    public static void main(String[] args) {
        // Crear un objeto libro solo para usar el procedimiento
        Libro libro = new Libro("", "", 0 , "");
        libro.procedimiento(); // Llamamos al método

    //Regla: Si el ciclo está fuera (en main) y quieres varios objetos independientes,
        // crea el objeto después de pedir los datos.
    }
}
