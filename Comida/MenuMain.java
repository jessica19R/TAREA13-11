package Comida;

public class MenuMain {
    public static void main(String[] args) {
        Menu menu1 = new Menu("menu especial",20.00);

        Lomo lomo1 = new Lomo("lomo saltado",18.90,"familiar");

        ArrozChaufa chaufa1 = new ArrozChaufa("mixto",15.50,"marroncito");

        //imprimiendo

        menu1.mostrarMenu();

        lomo1.mostrarMenu();
        lomo1.Detalles();

        chaufa1.mostrarMenu();
        chaufa1.opinion();

        System.out.println("agregados: " + Menu.totalMenu());
    }
}