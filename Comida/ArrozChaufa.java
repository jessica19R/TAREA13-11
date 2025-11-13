package Comida;

public class ArrozChaufa extends Menu{
    private String color;

    //constructor

    public ArrozChaufa(String nombre, Double precio, String color) {
        super(nombre, precio);
        this.color = color;
    }

    //metodos
    public void opinion() {
        System.out.println("tiene un color: "+ color);
    }
}
