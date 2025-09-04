import java.util.Scanner;

public class Registro {

    static class Estudiante {
        private String nombre;
        private String carrera;
        private String id;

        // Constructor vacío
        Estudiante() {
            this.nombre = "";
            this.carrera = "";
            this.id = "";
        }

        // Constructor con todos los atributos
        Estudiante(String nombre, String carrera, String id) {
            this.nombre = nombre;
            this.carrera = carrera;
            this.id = id;
        }

        // Getters
        public String getNombre()
        {
            return nombre;
        }
        public String getCarrera()
        {
            return carrera;
        }
        public String getId()
        {
            return id;
        }

        // Setters con validación
        public void setNombre(String nombre) {
            if (nombre != null && !nombre.trim().isEmpty()) {
                this.nombre = nombre;
            } else {
                System.out.println("Nombre inválido.");
            }
        }

        public void setCarrera(String carrera) {
            if (carrera != null && !carrera.trim().isEmpty()) {
                this.carrera = carrera;
            } else {
                System.out.println("Carrera inválida.");
            }
        }

        public void setId(String id) {
            if (id != null && id.length() == 8 && id.matches("\\d{8}")) {
                this.id = id;
            } else {
                System.out.println("ID inválido, debe tener 8 dígitos.");
            }
        }

        // Mostrar información
        public void mostrarInfo() {
            System.out.println("Nombre: " + nombre);
            System.out.println("Carrera: " + carrera);
            System.out.println("ID: " + id);
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Estudiante s = new Estudiante();


        do {
            System.out.print("Ingrese el nombre: ");
            String innombre = sc.nextLine();
            s.setNombre(innombre);
        } while (s.getNombre() == null || s.getNombre().isEmpty());



        do {
            System.out.print("Ingrese la carrera: ");
            String incarrera = sc.nextLine();
            s.setCarrera(incarrera);
        } while (s.getCarrera() == null || s.getCarrera().isEmpty());

        do {
            System.out.print("Ingrese ID (8 dígitos): ");
            String inputId = sc.nextLine();
            s.setId(inputId);
        } while (s.getId() == null || s.getId().isEmpty());


        System.out.println("\nDatos del estudiante:");
        s.mostrarInfo();
    }
}
