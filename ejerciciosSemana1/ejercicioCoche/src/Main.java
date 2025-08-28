import java.util.Scanner;
 class Coche {
    String marca;
    String modelo;
    int año;
    // Constructor de la clase Coche
     Coche(String marca, String modelo, int año){
         this.marca = marca;
         this.modelo = modelo;
         this.año = año;
     }
     void mostrarInfo(){
         System.out.println( " La marca del coche es: " + marca);
         System.out.println( " El modelo del coche es: " + modelo);
         System.out.println( " El año de coche es: " + año);
     }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Se manda a llamar de la importacpn del java.util.Scanner
        String op;
        System.out.println(" BIENVENIDO AL REGISTRO DE COCHES");

        do {
            //se pide al usuario que digute los datos del coche a registrar
            System.out.println(" Ingresa la marca del coche que desea registrar: ");
            String marca = sc.nextLine();
            System.out.println(" Ingresa el modelo del coche a registrar: ");
            String modelo = sc.nextLine();
            System.out.println(" Ingresa el año del coche a registrar: ");
            int año = sc.nextInt();
            sc.nextLine(); // limpia el buffer

            Coche micohe = new Coche(marca, modelo, año); // Se crear el objeto utilizando constructor de la clase

            System.out.println(" Los datos del coche ingresado son: ");
            micohe.mostrarInfo();


            System.out.println(" Desea agregar datos de otro coche? s/n");
            op = sc.nextLine();

        } while (op.equalsIgnoreCase("s"));
        System.out.println(" Gracias por hacer uso del programa");
    }
}