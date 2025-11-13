package CursoEduca;

public class Ingles extends Curso{
    private String puntos;

    //constructor


    public Ingles(String nombre, String horas, String puntos) {
        super(nombre, horas);
        this.puntos = puntos;
    }

    //metodos
    public void Habla(){
        System.out.println("me gusta hablar : "+ puntos);
    }
}
