package CursoEduca;

public class BaseDeDatos extends Curso{
    private String docente;

    //constructor


    public BaseDeDatos(String nombre, String horas, String docente) {
        super(nombre, horas);
        this.docente = docente;
    }

    //metodos
    public void detalles(){
        System.out.println("el docente acargo ; " + docente );
    }
}
