package preguntas;

import java.util.ArrayList;

public class Pregunta3_ArrayList {
    public static void main(String[] args) {
        ArrayList<String> estudiantes = new ArrayList<>();

        estudiantes.add("Julio");
        estudiantes.add("Gustavo");
        estudiantes.add("Kleider");
        estudiantes.add("Angela");
        estudiantes.add("Angel");

        System.out.println("Lista completa de estudiantes:");
        for (String nombre : estudiantes) {
            System.out.println("- " + nombre);
        }

        estudiantes.remove(2); 

        System.out.println("\nLista después de eliminar el tercer elemento:");
        for (String nombre : estudiantes) {
            System.out.println("- " + nombre);
        }
    }
}
