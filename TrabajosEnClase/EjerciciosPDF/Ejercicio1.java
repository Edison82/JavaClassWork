package TrabajosEnClase.EjerciciosPDF;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        int numero = 0;

        Scanner scanner=new Scanner(System.in);
        System.out.println("Digite un numero Entero:");

        numero=scanner.nextInt();

        if(numero%2==0){
            System.out.println("Este numero es par");
        }else  {
            System.out.println("Este numero es impar");
        }
    }

}
