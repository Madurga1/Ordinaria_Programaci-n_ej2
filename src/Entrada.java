import java.util.ArrayList;

public class Entrada {

    public static void main(String[] args) {


        ArrayList<Coche> lista = new ArrayList<>();


        lista.add(new Deportivo("Ferrari", "JD",    "1234ABC", 760, 3902, 280560, 840));
        lista.add(new Deportivo("Porsche", "KLM","5678DEF", 510, 3996, 175000, 607));


        lista.add(new TodoTerreno("Toyota",  "Arus", "9459XYZ", 302, 2755, 65080, 4));
        lista.add(new TodoTerreno("Land Rover", "Velar",  "4371GHI", 258, 1999, 72000, 4));


        System.out.println("Reprogramando motores..\n");
        for (Coche c : lista) {
            c.reprogramarMotor();
        }


        System.out.println(" Lista de coches\n");
        for (Coche c : lista) {
            System.out.println(c);
        }
    }
}