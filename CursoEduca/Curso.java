package CursoEduca;

public class Curso {
    private  String nombre;
    private String horas;

    //atributo estatico
    private static  int contarCurso=0;

    //constructor


    public Curso(String nombre, String horas) {
        this.nombre = nombre;
        this.horas = horas;
        contarCurso++;
    }
    public static  int TotalCurso(){
        return contarCurso;
    }

    //metodos
    public void mostrarInfo(){
        System.out.println("curso "+ nombre+ " con " + horas + " horas" );
    }
     //to string

    @Override
    public String toString() {
        return "Curso{" +
                "nombre='" + nombre + '\'' +
                ", horas='" + horas + '\'' +
                '}';
    }
    //get and set

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHoras() {
        return horas;
    }

    public void setHoras(String horas) {
        this.horas = horas;
    }
}
