package TrabajosEnClase.EjerciciosPDF;

import  java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        int numero1 = 0;
        int numero2 = 0;
        int resultado = 0;
        char operador;


        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingresa el primer numero:");
        numero1=scanner.nextInt();
        System.out.println("Ingresa el segundo numero:");
        numero2=scanner.nextInt();
        System.out.println("Ingresa el Operador:");
        operador=scanner.next().charAt(0);

        switch (operador) {
            case '+':
                resultado = numero1 + numero2;
                System.out.println("El resultado es: "+resultado);
                break;
            case  '-':
                resultado = numero1 - numero2;
                System.out.println("El resultado es: "+resultado);
                break;
            case  '*':
                resultado = numero1 * numero2;
                System.out.println("El resultado es: "+resultado);
                break;
            case  '/':
                resultado = numero1 / numero2;
                System.out.println("El resultado es: "+resultado);
                break;
            default:
                System.out.println("Error");
        }
    }
}
