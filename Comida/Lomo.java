package Comida;

public class Lomo extends Menu{
    private String porcion;

    //constructor

    public Lomo(String nombre, Double precio, String porcion) {
        super(nombre, precio);
        this.porcion = porcion;
    }

    //metodos
    public void Detalles(){
        System.out.println("la porcion es: "+ porcion);
    }
}
