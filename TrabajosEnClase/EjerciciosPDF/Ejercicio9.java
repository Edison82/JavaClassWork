package TrabajosEnClase.EjerciciosPDF;

import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        int opcion = 0;
        double valor = 0;

        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingrese el numero de una de las siguientes opciones:");
        System.out.println("---------------------------------");
        System.out.println("1: Celcius/Fahrenheit");
        System.out.println("2: Km/Millas");
        opcion=scanner.nextInt();

        switch ( opcion ) {
            case 1:
                System.out.println("---------Celcius Fahrenheit --------");
                System.out.println("Digita el valor de Celcius a Converir");
                valor = scanner.nextDouble();

                double fahrenheit = (valor * 9/5) + 32;

                System.out.println("El valor en Fahrenheit es: " + fahrenheit );
                break;
            case 2:
                System.out.println("---------Km/Millas Fahrenheit --------");
                System.out.println("Digita el valor de Km/Millas a Converir");
                valor = scanner.nextDouble();
                double millas = (valor * 0.62137);
                System.out.println("El valor en Km es: " + millas);
                break;
            default:
                System.out.println("Ingresa una opcion valida");
        }
    }
}
