package FigurasGeometricas;

public class Rectangulo extends Figuras {
    private String tamaño;

    //constructor

    public Rectangulo(String nombre, int lados, String tamaño) {
        super(nombre, lados);
        this.tamaño = tamaño;
    }


    //metodo

    public void mostrarDetalles(){
        System.out.println("soy un: "+ getNombre()  + " " + tamaño);
    }
}
