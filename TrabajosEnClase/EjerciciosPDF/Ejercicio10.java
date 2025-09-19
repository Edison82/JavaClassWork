package TrabajosEnClase.EjerciciosPDF;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        int saldoIni = 1000;
        int opcion = 0;
        int valorRetirar = 0;
        int valorDepositar = 0;

        Scanner scanner=new Scanner(System.in);
        System.out.println("---- Cajero Automatico -----");
        System.out.println("-------------------------");
        System.out.println("1: Consultar");
        System.out.println("2: Retirar");
        System.out.println("3: Depositar");
        System.out.println("4: Salir");

        opcion=scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Tu saldo es de: " + saldoIni + "   $ ");
                break;
            case 2:
                System.out.println("Cual es el valor a Retirar: ");
                valorRetirar=scanner.nextInt();

                if (valorRetirar<=saldoIni){
                    int saldoReti = (saldoIni - valorRetirar);
                    System.out.println("Se a retirado con Exito");
                    System.out.println("Tu nuevo Saldo es de: " + saldoReti);
                }else {
                    System.out.println("Tu retiro excede tu Saldo");
                }
                break;
            case 3:
                System.out.println("Cual es tu valor a Depositar");
                valorDepositar=scanner.nextInt();
                if (valorDepositar> 0){
                    int saldoNuevo = (valorDepositar + saldoIni );
                    System.out.println("Se a Depositado con Exito " + valorDepositar);
                    System.out.println("Tu nuevo Saldo es de: " + saldoNuevo);
                }else  {
                    System.out.println("Tu deposito debe ser mayor a $ 0");
                }
                break;
            case 4:
                System.out.println("-------------------");
                System.out.println("Saliendo........");
                System.out.println("Vuelve Pronto.......");
                break;
            default:
                System.out.println("¡¡¡¡¡ Marca una opcion valida !!!!!");
        }

    }

}

