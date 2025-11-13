package Comida;

public class Menu {
    private String nombre;
    private Double precio;

    //atributo estatico
    private static int contarMenu=0;

    //constructor

    public Menu(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
        contarMenu++;
    }
    public static int totalMenu(){
        return contarMenu;
    }

    //metodos
    public void mostrarMenu(){
        System.out.println("menu del dia: " + nombre + " "+ " su precio es: " + precio );
    }

    //to string

    @Override
    public String toString() {
        return "Menu{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                '}';
    }

    //get and set

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
