package FigurasGeometricas;

public class Triangulo extends Figuras{
    private  String color;

    //constructor

    public Triangulo(String nombre, int lados, String color) {
        super(nombre, lados);
        this.color = color;
    }

    //metodos
    public void detalles(){
        System.out.println("soy un: " + getNombre()+ " y soy de color: " + color);
    }
}
