package punto4;

import java.util.LinkedList;

public class RecursividadLinkedList {

    //método recursivo para sumar los elementos
    public static int sumarRecursivo(LinkedList<Integer> lista) {
        //caso base
        if (lista.isEmpty()) {
            return 0;
        }

        //caso recursivo: tomar el primer elemento y sumarlo con el resto
        int primero = lista.removeFirst();  // elimina y obtiene el primer elemento
        return primero + sumarRecursivo(lista);
    }

    public static void main(String[] args) {
        //declarar la LinkedList con al menos 7 números
        LinkedList<Integer> numeros = new LinkedList<>();
        numeros.add(3);
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        numeros.add(4);
        numeros.add(6);

        System.out.println("Lista original: [3, 5, 2, 8, 1, 4, 6]");

        //llamar al método recursivo
        int suma = sumarRecursivo(new LinkedList<>(numeros));
        // se pasa una copia para no modificar la lista original

        //Mostrar resultado
        System.out.println("Suma total (recursiva): " + suma);
    }
}


