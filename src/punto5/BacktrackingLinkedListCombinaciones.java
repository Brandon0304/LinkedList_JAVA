package punto5;

import java.util.LinkedList;

public class BacktrackingLinkedListCombinaciones {

    //imprime todas las parejas ordenadas
    public static void generarCombinaciones(LinkedList<String> letras, LinkedList<String> path, int targetLen) {
        //caso base: cuando el path tiene la longitud requerida, imprimimos y retornamos
        if (path.size() == targetLen) {
            // Mostrar resultado: concatenar elementos del path
            StringBuilder sb = new StringBuilder();
            for (String s : path) sb.append(s);
            System.out.println(sb.toString());
            return;
        }

        // Recorremos por índice porque vamos a quitar y volver a insertar en la misma LinkedList
        for (int i = 0; i < letras.size(); i++) {
            //elegir: tomamos el elemento en la posición i
            String elegido = letras.remove(i);   // quita temporalmente de la lista de disponibles
            path.addLast(elegido);               // lo agregamos a la construcción actual

            //llamada recursiva: avanzamos una posición en la combinación
            generarCombinaciones(letras, path, targetLen);

            // Retroceso (Backtracking):
            // - Deshacemos la última decisión para explorar otras alternativas.
            // - Removemos del path el último agregado
            // - Restauramos el elemento a su posición original en 'letras'
            path.removeLast();
            letras.add(i, elegido);
        }
    }

    public static void main(String[] args) {
        //declarar LinkedList<String> con letras
        LinkedList<String> letras = new LinkedList<>();
        letras.add("A");
        letras.add("B");
        letras.add("C");
        letras.add("D");

        //preparar estructura 'path' también como LinkedList
        LinkedList<String> path = new LinkedList<>();

        //Generar todas las "combinaciones" de longitud 2

        generarCombinaciones(letras, path, 2);
    }
}






