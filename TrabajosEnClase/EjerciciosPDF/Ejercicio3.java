package TrabajosEnClase.EjerciciosPDF;
import  java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        int edad = 0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingrese su edad");
        edad = scanner.nextInt();

        if (edad < 18){
            System.out.println("Eres un Niño");
        } else if (edad >= 18 && edad < 30){
            System.out.println("Eres un Adolescente");
        } else {
            System.out.println("Eres un Adulto");
        }
    }
}
