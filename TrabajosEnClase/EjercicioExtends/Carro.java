package TrabajosEnClase.EjercicioExtends;

public class Carro extends Vehiculo {

    public Carro(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void  hacerSonido() {
        System.out.println("Piiiiiiiiippp");
    }
}
