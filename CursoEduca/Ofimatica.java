package CursoEduca;

public class Ofimatica extends Curso{
    private String credito;

    //contructor

    public Ofimatica(String nombre, String horas, String credito) {
        super(nombre, horas);
        this.credito = credito;
    }

    //metodos
    public void mostrarPuntos(){
        System.out.println("tiene : " + credito);
    }
}
