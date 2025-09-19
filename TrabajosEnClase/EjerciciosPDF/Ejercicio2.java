package TrabajosEnClase.EjerciciosPDF;
import java.util.Scanner;
public class Ejercicio2 {

    public static void main(String[] args) {
        int numero1 = 0;
        int numero2 = 0;
        int numero3 = 0;
        Scanner scanner=new Scanner(System.in);
        System.out.println("Ingrese el numero 1:");
        numero1 = scanner.nextInt();

        System.out.println("Ingrese el numero 2:");
        numero2 = scanner.nextInt();

        System.out.println("Ingrese el numero 3:");
        numero3 = scanner.nextInt();

        if(numero1 > numero2 && numero1 > numero3){
            System.out.println("El numero 1 es el mayor");
        }else if (numero2 > numero1 && numero2 > numero3) {
            System.out.println("El numero 2 es el mayor");
        }else {
            System.out.println("El numero 3 es el mayor");
        }
    }
}
