package punto3;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListasCombinadas {
    public static void main(String[] args) {

        //declarar las listas
        ArrayList<Integer> numerosArray = new ArrayList<>();
        LinkedList<Integer> numerosLinked = new LinkedList<>();

        //llenar ambas con los mismos 10 números
        for (int i = 1; i <= 10; i++) {
            numerosArray.add(i);
            numerosLinked.add(i);
        }

        System.out.println("ArrayList inicial: " + numerosArray);
        System.out.println("LinkedList inicial: " + numerosLinked);

        //eliminar los números pares de cada lista
        // Usando removeIf (Java 8+)
        numerosArray.removeIf(n -> n % 2 == 0);
        numerosLinked.removeIf(n -> n % 2 == 0);

        System.out.println("\nDespués de eliminar pares:");
        System.out.println("ArrayList: " + numerosArray);
        System.out.println("LinkedList: " + numerosLinked);

        //comparar tamaños finales
        System.out.println("\nTamaño final ArrayList: " + numerosArray.size());
        System.out.println("Tamaño final LinkedList: " + numerosLinked.size());

    }
}
