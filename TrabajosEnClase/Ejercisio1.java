package TrabajosEnClase;
import java.util.Scanner;
public class Ejercisio1 {
    //Ejercisio de peso a Dollar
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Ingresa la cantidad de pessos: ");
    int pessoa = scanner.nextInt();
    int dollar = 4500;
    System.out.println("Imp..."+ pessoa / dollar + "Dollar");
    }
}
