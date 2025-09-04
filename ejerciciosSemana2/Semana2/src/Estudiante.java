import java.util.Scanner;

public class Estudiante {
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Scanner input = new Scanner(System.in);
        this.nombre = nombre.toLowerCase().replaceAll("\\s ", "");
    }

    public static void main(String[] args) {

    }
}
