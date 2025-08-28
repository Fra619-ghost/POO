import java.util.Scanner;


class CuentaBancaria {
    String titular;
    double saldo;

    // Constructor
    CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // Método para depositar dinero
    void depositar() {
        Scanner sc = new Scanner(System.in);


        System.out.print("Digite el monto a depositar: ");
        double deposito = sc.nextDouble();
        sc.nextLine(); // limpiar buffer

        this.saldo += deposito;

        System.out.println("Depositando...");
        System.out.println("Saldo actual: " + this.saldo);
    }

    void retirar(){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite el monto a retirar: ");
        double monto = sc.nextDouble();

        if (this.saldo >= monto) {
            this.saldo -= monto;
            System.out.println("Retirando...");
            System.out.println("Saldo actual: " + this.saldo);
        }else {
            System.out.println("Saldo insuficiente");
        }


    }





    // Método para mostrar datos de  cuenta
    void mostrarCuenta() {
        System.out.println("\n--- Datos de la cuenta ---");
        System.out.println("Titular: " + this.titular);
        System.out.println("Saldo: " + this.saldo);
    }
}


public class cuentaBancara {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear la cuenta
        System.out.print("Ingrese el titular de la cuenta: ");
        String titular = sc.nextLine();

        CuentaBancaria cuenta = new CuentaBancaria(titular, 0);


        int op;
        do {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Mostrar cuenta");
            System.out.println("4. Salir");
            System.out.print("Elija una de las 4 opciones: ");
            op = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (op) {
                case 1:
                    cuenta.depositar();
                    break;
                case 2:
                    cuenta.retirar();
                    break;
                case 3:
                    cuenta.mostrarCuenta();
                    break;
                case 4:
                    System.out.println(" GRACIAS POR USAR EL PROGRAMA");
                    System.exit(0);
                    default:
                        System.out.println(" opcion incorrecto");
            }

        }while(op != 4);


















        cuenta.depositar();

        cuenta.retirar();

        cuenta.mostrarCuenta();


    }
}
