package TrabajosEnClase.EjercicioExtends;

public class Vehiculo {

    String marca;
    String modelo;

    public Vehiculo(String Marca, String Modelo) {
        this.marca = Marca;
        this.modelo = Modelo;
    }

    public  void hacerSonido() {
        System.out.println("Hacer sonido");
    }


}
