package TrabajosEnClase.EjerciciosPDF;

import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        double nota = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua nota: ");
        nota = scanner.nextDouble();

        if (nota >= 0 && nota < 50) {
            System.out.println("F");
        }else if (nota > 50 && nota <= 100) {
            System.out.println("A");
        }
    }
}
