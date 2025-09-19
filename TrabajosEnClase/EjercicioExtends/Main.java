package TrabajosEnClase.EjercicioExtends;

import clase7.Gato;

import java.util.Date;

public class Main {
    public static void main(String[] args) {

        Vehiculo vehiculo = new Vehiculo( "Toyota", "Hilux");
        Carro carro = new Carro("Mazda", "03");
        Moto moto = new Moto("Yamaha", "R6");

        System.out.println(moto.marca);
        moto.hacerSonido();
        System.out.println(carro.marca);
        carro.hacerSonido();


    }
}
