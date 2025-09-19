package TrabajosEnClase;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Scanner;

public class ListadeCompras {
    public static void main(String[] args) {
    Scanner scanner=new Scanner(System.in);
    List<String> listaCompras = new ArrayList<>();

    System.out.println("---------Ingresa tu lista de Compras--------");
        System.out.println("Dejar de ingresar compras escribe -- x --");
    
        String compra = " ";

    do{
        System.out.println("Introduce tu compra: # "+  (listaCompras.size()+1));
        compra = scanner.nextLine();

        if (!compra.equals("x")) {
            listaCompras.add(compra);
        }

    } while (!compra.equals("x"));
    System.out.println("¡¡¡ Lista Guardada con Exito !!!!");
    
    String option = " ";
    String nombreEliminar = " ";
    do {
        System.out.println("---------------------------");
        System.out.println("Que quieres hacer con la lista de compras?");
        System.out.println("---------------------------");
        System.out.println("Para ver lista de compras escribe -- v --");
        System.out.println("Para eliminar compras escribe - b - al final del nombre");
        
        option = scanner.nextLine();
        
        if (option.equals("v")) {
            System.out.println(listaCompras);
        } else if (option.equals("b")) {
            System.out.println(listaCompras);
            System.out.println("¡¡¡¡ Cual deseas eliminar  !!!!");

            nombreEliminar = scanner.nextLine();

            for(int i=0;i < listaCompras.size() - 1; i++){
                if (nombreEliminar.equals(listaCompras.get(i)) ){
                    listaCompras.remove(i);
                    System.out.println("Compra Eliminada !!!!");
                    System.out.println(listaCompras);
                }
            }

        }else {
            System.out.println("Opcion no permitida");
        }
    } while (option.equals("v") && option.equals("b") );

    }
}
