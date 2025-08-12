package CuentaBancaria;

import java.util.Scanner;

public class CuentaBancaria {

    private String titular;
    private Integer numeroCuenta;
    private Float saldo;
    private String password;

    // constructor 
    public CuentaBancaria(String titular, Integer numeroCuenta, String password) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0F; // saldo inicial en 0
        this.password = password;
    }

    public Boolean ConfirmacionCuenta() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular: ");
        String titularP = scanner.nextLine();

        System.out.print("Ingrese la contraseña: ");
        String passwordP = scanner.nextLine();

        if (titular.equals(titularP) && password.equals(passwordP)) {
            System.out.println("Validación de datos exitosa, bienvenid@ " + titularP);
            return true;
        } else {
            System.out.println("Error, vuelva a intentarlo");
            return false;
        }
    }

    public void infoCuenta() {
        System.out.println("\nInformación de cuenta "+numeroCuenta );
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: " + saldo + "$");
        System.out.println("\n");
    }

    public void depositar() { 

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad que desea depositar: ");
        Float cantidad = scanner.nextFloat();

        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito realizado con éxito. Saldo actual: " + saldo + "$");
        } else {
            System.out.println("Error, cantidad inválida.");
        }
    }

    public void retirar(){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad que desea retirar: ");
        Float cantidad = scanner.nextFloat();

        if(saldo <= 0){
            System.out.println("No se puede realizar el retiro, su saldo es insuficiente.");
        } else if(cantidad <= 0){
            System.out.println("Cantidad inválida, el retiro no puede ser realizado");
        } else if(cantidad > saldo){
            System.out.println("No se puede realizar el retiro, su saldo es insuficiente.");
        } else {
            saldo -= cantidad;
            System.out.println("Retiro de "+cantidad + "$ realizado con éxito. Saldo actual: " + saldo + "$");
        }
    }

    public void transferir(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad que desea transferir: ");
        Float cantidad = scanner.nextFloat();
        scanner.nextLine(); 

        System.out.print("Ingrese el nombre de la persona a quien quiere transferir: ");
        String persona = scanner.nextLine();

        if(saldo <= 0){
            System.out.println("No se puede realizar la transferencia, su saldo es insuficiente.");
        } else if(cantidad <= 0){
            System.out.println("Cantidad inválida, la transferencia no puede ser realizada");
        } else if(cantidad > saldo){
            System.out.println("No se puede realizar la transferencia, su saldo es insuficiente.");
        } else {
            saldo -= cantidad;
            System.out.println("Transferencia de "+cantidad + "$ a "+persona+" realizada con éxito. Saldo actual: " + saldo + "$");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Crear cuenta
        System.out.print("Ingrese el titular: ");
        String titular = scanner.nextLine();

        System.out.print("Ingrese el número de cuenta: ");
        Integer numeroCuenta = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese la contraseña: ");
        String password = scanner.nextLine();

        CuentaBancaria cuenta = new CuentaBancaria(titular, numeroCuenta, password);

        if (cuenta.ConfirmacionCuenta()) {
            Integer opc;

            do {

                System.out.println("\nOpciones:");
                System.out.println("1. Ver información de la cuenta");
                System.out.println("2. Depositar dinero");
                System.out.println("3. Retirar dinero");
                System.out.println("4. Transferir");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                opc = scanner.nextInt();
                scanner.nextLine(); 

                switch (opc) {

                    case 1:
                        cuenta.infoCuenta();
                        break;

                    case 2:
                        cuenta.depositar();
                        break;

                    case 3:
                        cuenta.retirar();
                        break;

                    case 4:
                        cuenta.transferir();
                        break;

                    case 5:
                        System.out.println("¡Ta luego!");
                        break;

                    default:
                        System.out.println("Opción inválida, por favor ingrese de nuevo");
                        break;

                }
            } while (opc != 5);
        } else {
            System.out.println("Error");
        }

        scanner.close();
    }
}
