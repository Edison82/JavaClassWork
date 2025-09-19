package TrabajosEnClase.EjerciciosPDF;

import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        int numeroMes = 0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Digita un numero de mes: ");
        numeroMes=scanner.nextInt();

        switch (numeroMes) {
            case 1:
                System.out.println("Verano");
                break;
            case 2:
                System.out.println("Invierno");
                break;
            case 3:
                System.out.println("Verano");
                break;
            case 4:
                System.out.println("Verano");
                break;
            case 5:
                System.out.println("Invierno");
                break;
            case 6:
                System.out.println("Verano");
                break;
            case 7:
                System.out.println("Verano");
                break;
            case 8:
                System.out.println("Invierno");
                break;
            case 9:
                System.out.println("Invierno");
                break;
            case 10:
                System.out.println("Invierno");
                break;
            case 11:
                System.out.println("Verano");
                break;
            case 12:
                System.out.println("Verano");
                break;
            default:
                System.out.println("Error");
        }
    }
}
