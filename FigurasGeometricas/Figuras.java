package FigurasGeometricas;

public class Figuras {
    private String nombre;
    private int lados;

    //atributo statico
    private static int contarFiguras = 0;

    //constructor

    public Figuras(String nombre, int lados) {
        this.nombre = nombre;
        this.lados = lados;
        contarFiguras++;
    }
    //metodos
    public void mostrarFigura(){
        System.out.println("soy la figura: " + nombre + " y tengo : "+ lados + " lados");
    }

    //to string

    @Override
    public String toString() {
        return "Figuras{" +
                "nombre='" + nombre + '\'' +
                ", lados=" + lados +
                '}';
    }

    //get and set

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getLados() {
        return lados;
    }

    public void setLados(int lados) {
        this.lados = lados;
    }
}
