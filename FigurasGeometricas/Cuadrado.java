package FigurasGeometricas;

public class Cuadrado extends Figuras{
    private int angulo;

    //constructor

    public Cuadrado(String nombre, int lados, int angulo) {
        super(nombre, lados);
        this.angulo = angulo;
    }

    //metodo
    public void mostrarAngulo(){
        System.out.println("soy un: "+ getNombre() + " y tengo " + angulo);
    }
}
