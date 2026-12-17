package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    public void run(){
        System.out.println("Ejercicio 3.06: Copia independiente de pila.");

        //Caso 1 de tabla: [1, 2, 3] (3 es top).
        Deque<Integer> org1 = crearPila(new int[]{1,2,3});
        Deque<Integer> cop1 = copiarPila(org1);
        imprimirResultado("Caso 1 [1, 2, 3]", org1, cop1);

        //Caso 2 de tabla: pila vacia [].
        Deque<Integer> org2 = crearPila(new int[]{});
        Deque<Integer> cop2 = copiarPila(org2);
        imprimirResultado("Caso 1 [1, 2, 3]", org2, cop2);

        //Caso 3 de tabla: [5, 5] repetidos.
        Deque<Integer> org3 = crearPila(new int[]{5,5});
        Deque<Integer> cop3 = copiarPila(org3);
        imprimirResultado("Caso 1 [1, 2, 3]", org3, cop3);

        //Caso Ad. Hacer pop() en la copia sin alterar original.
        Deque<Integer> orgAd = crearPila(new int[]{10,20});
        Deque<Integer> copAd = copiarPila(orgAd);
        copAd.pop();
        imprimirResultado("Caso 1 [1, 2, 3]", orgAd, copAd);
    }

    //logida dada: Crear una copia independiente de una pila de enteros con el mismo orden LIFO
    //usando exclusivamente operaciones de pila.

    public Deque<Integer> copiarPila(Deque<Integer> org){
        if (org == null) {
            throw new IllegalArgumentException("La pila original no debe ser nula");
        }

        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> cop = new ArrayDeque<>();

        //Bucle While 1 vacia el propio original destinando a auxiliar invirtiendo orden LIFO
        while (!aux.isEmpty()) {
            aux.push(org.pop());
        }

        //Bucle While 2: Vacia auxiliar y restaura cada elemento tanto en original como en copia recuperando el LIFO
        while (!aux.isEmpty()) {
            int elemen = aux.pop();
            org.push(elemen);
            cop.push(elemen); 
        }

        return cop;
    }

    //Construye una pila con el ArrayDeque donde el ultimo que ingresa queda en 
    // el top (cima).
    private Deque<Integer> crearPila(int[] valores){
        Deque<Integer> pila = new ArrayDeque<>();
        for(int valor: valores){
            pila.push(valor);
        }
        return pila;
    }

    private void imprimirResultado(String etiqueta, Deque<Integer> org, Deque<Integer> cop ){
        System.out.println(
            etiqueta
            + "-> Original: " + formatearPila(org)
            + " | Copia: " + formatearPila(cop)
        );
    }

    private String formatearPila(Deque<Integer> pila){
        Object[] elementos = pila.toArray();
        StringBuilder sb = new StringBuilder("[");
        for(int i = elementos.length - 1; i >= 0; i--){
            sb.append(elementos[i]);
            if (i > 0) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    

}
