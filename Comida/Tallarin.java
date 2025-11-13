package Comida;

public class Tallarin extends Menu{
    private String tipoFideo;

    //constructor


    public Tallarin(String nombre, Double precio, String tipoFideo) {
        super(nombre, precio);
        this.tipoFideo = tipoFideo;
    }

    //metodos
    public void mostrarFideos(){
        System.out.println("este fideo es : "+ tipoFideo);
    }
}
