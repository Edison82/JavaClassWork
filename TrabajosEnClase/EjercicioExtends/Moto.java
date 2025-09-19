package TrabajosEnClase.EjercicioExtends;

public class Moto  extends Vehiculo{

    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void hacerSonido() {
        System.out.println("pip pip");
    }
}
