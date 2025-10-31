package punto1;

import java.util.ArrayList;
import java.util.LinkedList;

public class ListasBasicas {
    public static void main(String[] args) {
        // Crear ambas estructuras
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();

        // Agregar elementos
        arrayList.add("A");
        arrayList.add("B");
        arrayList.add("C");

        linkedList.add("X");
        linkedList.add("Y");
        linkedList.add("Z");

        System.out.println("ArrayList inicial: " + arrayList);
        System.out.println("LinkedList inicial: " + linkedList);

        // Eliminar un elemento
        arrayList.remove("B");      // elimina por valor
        linkedList.removeFirst();   // elimina el primer elemento

        System.out.println("\nArrayList después de eliminar: " + arrayList);
        System.out.println("LinkedList después de eliminar: " + linkedList);

        // Mostrar todos los elementos
        System.out.println("\nRecorriendo ArrayList:");
        for (String s : arrayList) {
            System.out.println("- " + s);
        }

        System.out.println("\nRecorriendo LinkedList:");
        for (String s : linkedList) {
            System.out.println("- " + s);
        }
    }
}




