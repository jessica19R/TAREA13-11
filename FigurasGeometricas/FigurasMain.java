package FigurasGeometricas;

import org.w3c.dom.css.Rect;

public class FigurasMain {
    public static void main(String[] args) {

        Figuras figura1 = new Figuras("pentágono",5);
        Cuadrado cuadrado1 = new Cuadrado("cuadrilatero",4,90);
        Triangulo triangulo1 = new Triangulo("equilatero",3,"azul");
        Rectangulo rectangulo1 = new Rectangulo("rectangulo",4,"grande");


        //mostrando

        figura1.mostrarFigura();
        cuadrado1.mostrarAngulo();
        triangulo1.detalles();
        rectangulo1.mostrarDetalles();
    }
}
