package CursoEduca;

        public class CursoMain {
            public static void main(String[] args) {

       Curso curso1 = new Curso("matematica","12");
       BaseDeDatos BD1 = new BaseDeDatos("SQL","10","juan perez");
       Ofimatica ofimatica1 = new Ofimatica("excel","15","25");
       Ingles Ingles1 = new Ingles("lengua matrerna","9","20");

       //
        curso1.mostrarInfo();
        BD1.detalles();
        ofimatica1.mostrarPuntos();
        Ingles1.Habla();

    }
}
