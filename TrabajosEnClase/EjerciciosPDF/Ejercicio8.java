package TrabajosEnClase.EjerciciosPDF;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        double numero = 0;

        Scanner scanner=new Scanner(System.in);
        System.out.println("Digita un numero");

        numero=scanner.nextDouble();

        if (numero > 0){
            System.out.println("Tu numero es Positivo");
        }else if (numero < 0){
            System.out.println("Tu numero es Negativo");
        }else {
            System.out.println("Tu numero es cero");
        }
    }
}
