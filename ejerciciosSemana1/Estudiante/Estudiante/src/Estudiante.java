import java.util.Scanner;

class Estudiante1 {
    String nombre;
    String matricula;
    double promedio;

    Estudiante1(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    void aproboReprobo() {
        Scanner sc = new Scanner(System.in);
        String op;

        do {
            // Validar nombre
            do {
                System.out.println("Ingresa el nombre del estudiante:");
                this.nombre = sc.nextLine();
                if (this.nombre.trim().isEmpty()) {
                    System.out.println("El nombre no puede estar vacío.");
                }
            } while (this.nombre.trim().isEmpty());

            // Validar matrícula
            do {
                System.out.println("Ingresa la matrícula del estudiante:");
                this.matricula = sc.nextLine();
                if (this.matricula.trim().isEmpty()) {
                    System.out.println(" La matrícula no puede estar vacía.");
                }
            } while (this.matricula.trim().isEmpty());

            // Validar promedio
            boolean promedioValido = false;
            do {
                System.out.println("Ingresa el promedio del estudiante (0 - 100): ");
                if (sc.hasNextDouble()) {
                    this.promedio = sc.nextDouble();
                    sc.nextLine(); // limpiar buffer
                    if (this.promedio >= 0 && this.promedio <= 100) {
                        promedioValido = true;
                    } else {
                        System.out.println(" El promedio debe estar entre 0 y 100.");
                    }
                } else {
                    System.out.println(" Debes ingresar un número válido.");
                    sc.nextLine(); // limpiar entrada inválida
                }
            } while (!promedioValido);

            // Mostrar resultados
            mostrarEstudiante();
            if (this.promedio >= 70) {
                System.out.println("Estudiante está APROBADO!!");
            } else {
                System.out.println("El estudiante está REPROBADO!!");
            }

            // Preguntar si quiere otro
            System.out.println("¿Desea ingresar otro estudiante? (s/n)");
            op = sc.nextLine();

        } while (op.equalsIgnoreCase("s"));
    }

    void mostrarEstudiante() {
        System.out.println("============= Datos estudiante ============ ");
        System.out.println("Nombre del estudiante: " + this.nombre);
        System.out.println("Matrícula del estudiante: " + this.matricula);
        System.out.println("Promedio del estudiante: " + this.promedio);
        System.out.println("=========================================== ");
    }
}

public class Estudiante {
    public static void main(String[] args) {
        Estudiante1 estudiante = new Estudiante1("", "", 0);
        estudiante.aproboReprobo();
        System.out.println("GRACIAS POR USAR EL PROGRAMA!! ");
    }
}
