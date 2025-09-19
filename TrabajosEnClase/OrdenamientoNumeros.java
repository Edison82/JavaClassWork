package TrabajosEnClase;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class OrdenamientoNumeros {

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    List<String>lista = new ArrayList<>();

    System.out.println("----- Ingresa los numeros a Guardar para ordenar de menor a Mayor -----");
    System.out.println("Si quieres dejar de Ingresar numeros escribe -- x -- ");
    String elemento = " ";

    do{
        System.out.println("Ingresa el elemento #" + (lista.size()+1) );
        elemento = scanner.nextLine();

        if (!elemento.equals("x")) {
            lista.add(elemento);
        }
    } while(!elemento.equals("x"));
        System.out.println("¡¡¡¡ Lista guardada !!!!");
        System.out.println(lista);

    //Convertir strings a decimales

    ArrayList<Double>nuevaList = new ArrayList<>();

    for (String tem : lista) {
        nuevaList.add(Double.parseDouble(tem));
    }

    int min = 0;
    double temp = 0;

    for (int i=0; i<nuevaList.size() - 1;i++) {
        min = i;

        for(int j=i+1; j<nuevaList.size();j++) {
            if (nuevaList.get(j) < nuevaList.get(min)) {
                min = j;
            }
        }
        temp = nuevaList.get(i);
        nuevaList.set(i, nuevaList.get(min)) ;
        nuevaList.set(min, temp);
    }

    //Imprimir los numeros
    System.out.println("-----------Lista ordenada menor a Mayor-----------");
    for(int position = 0; position < nuevaList.size(); position++){

        System.out.println(nuevaList.get(position));
    }

    scanner.close();
}
}
