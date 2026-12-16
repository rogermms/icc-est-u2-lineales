package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    public void run(){
        System.out.println("Ejercicio 3.07: Eliminacion de x valor.");

        //Caso 1 de tabla: pila [2, 4, 2, 7], obj = 2 -> [4,7]; cantidad = 2.
        Deque<Integer> pila1 = crearPila(new int[]{2, 4, 2, 7});
        int elim1 = eliminarValor(pila1, 2);
        imprimirResultado("Caso 1 [2, 4, 2, 7]; obj = 2", pila1, elim1);

        //Caso 2 de tabla: pila [1, 3], obj = 8 -> [1, 3]; cantidad = 0.
        Deque<Integer> pila2 = crearPila(new int[]{1, 3});
        int elim2 = eliminarValor(pila2, 8);
        imprimirResultado("Caso 2 [1, 3]; obj = 8", pila2, elim2);

        //Caso 3 de tabla: pila [5, 5], obj = 5 -> []; cantidad = 2.
        Deque<Integer> pila3 = crearPila(new int[]{5, 5});
        int elim3 = eliminarValor(pila3, 5);
        imprimirResultado("Caso 3 [5, 5]; obj = 5", pila3, elim3);

        //Caso Ad de tabla: pila [], obj = 9 -> []; cantidad = 0.
        Deque<Integer> pilaAd = crearPila(new int[]{});
        int elim4 = eliminarValor(pilaAd, 9);
        imprimirResultado("Caso Ad []; obj = 9", pilaAd, elim4);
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

    public int eliminarValor(Deque<Integer> pila, int obj){
        if (pila == null) {
            throw new IllegalArgumentException("La pila no debe ser nula");
        }

        Deque<Integer> aux = new ArrayDeque<>();
        int elim = 0;

        //1er while: extrae de la pila y guarda auxiliar solo valores distintos 
        // al objetivo, si coinciden se descartan y cuentan.

        while (!pila.isEmpty()) {
            int act = pila.pop();
            if (act == obj) {
                elim++;
            }else{
                aux.push(act);
            }
        }

        //2do while: devuelve los elementos conservados en aux para pila 
        // y restaura el orden LIFO original

        while (!aux.isEmpty()) {
            pila.push(aux.pop());
        }

        return elim;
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

    private void imprimirResultado(String etiqueta, Deque<Integer> pilaFin, int elim){
        System.out.println(etiqueta + "-> Estado final: " + formatearPila(pilaFin) + "; cantidad: " + elim);

    }
}
