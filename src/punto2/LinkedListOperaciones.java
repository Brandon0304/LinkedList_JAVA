package punto2;

import java.util.LinkedList;

public class LinkedListOperaciones {
    public static void main(String[] args) {
        //Declarar la lista y agregar cinco nombres
        LinkedList<String> nombres = new LinkedList<>();
        nombres.add("Valentina");
        nombres.add("Carlos");
        nombres.add("Laura");
        nombres.add("Andrés");
        nombres.add("Sofía");
        System.out.println("Lista inicial: " + nombres);

        //Mostrar el primer y último elemento
        System.out.println("Primer elemento: " + nombres.getFirst());
        System.out.println("Último elemento: " + nombres.getLast());

        //Insertar en la segunda posición y eliminar el cuarto
        nombres.add(1, "Mariana");   // posición 1 = segunda
        nombres.remove(3);           // elimina el cuarto elemento (índice 3)
        System.out.println("Después de insertar y eliminar: " + nombres);

        //Recorrer la lista mostrando posición y elemento
        System.out.println("\nRecorrido de la lista:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.println("Posición " + i + ": " + nombres.get(i));
        }

        //Mostrar tamaño final
        System.out.println("\nTamaño final de la lista: " + nombres.size());
    }
}
