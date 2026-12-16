package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio3 {
    public void run(){
        System.out.println("Ejercicio 3.03: Extracc de ultimos k elemen.");

        //Caso 1 de la tabla: pila del 1 al 3; con 3 en el top y k = 2
        Deque<Integer> pila1 = crearPila(new int[]{1,2,3});
        int k1 = 2;
        int[] ext1 = extraerUltimosK(pila1, k1);
        imprimirCaso("Caso 1 de tabla", new int[]{1,2,3}, k1, ext1, pila1);

        //Caso 2 de la tabla: pila de 1; con k = 5 (k superando el tamaño de pila2)
        Deque<Integer> pila2 = crearPila(new int[]{1});
        int k2 = 5;
        int[] ext2 = extraerUltimosK(pila2, k2);
        imprimirCaso("Caso 2 de tabla", new int[]{1}, k2, ext2, pila2);

        //Caso 3 de la tabla: pila de 1 y k = 0 (no hay modificacion)
        Deque<Integer> pila3 = crearPila(new int[]{1});
        int k3 = 0;
        int[] ext3 = extraerUltimosK(pila3, k3);
        imprimirCaso("Caso 3 de tabla", new int[]{1}, k3, ext3, pila3);

        //Caso Ad. De la tabla: pila sin caract (0) y k = 3
        Deque<Integer> pila4 = crearPila(new int[]{});
        int k4 = 3;
        int[] ext4 = extraerUltimosK(pila4, k4);
        imprimirCaso("Caso Ad. de tabla", new int[]{}, k4, ext4, pila4);

    }

    //Retira hasta un limite (k) elementos y los retorna en un arreglo con el orden extraido.

    public int[] extraerUltimosK(Deque<Integer> pila, int k){
        if(pila == null){
            throw new IllegalArgumentException("La pila no debe ser nula");
        }
        if (k < 0) {
            throw new IllegalArgumentException("k debe ser entero no neg");
        }

        //Si k = 0 o pila vacia, no extrae nada y devuelve el arreglo vacio
        int cantidadAExt = Math.min(k, pila.size());
        int[] resultado = new int[cantidadAExt];

        //Bucle de for que extrae "cantidadAExt" elementos desde el top
        // y los guarda en arreglo en orden de salida

        for(int i = 0; i < cantidadAExt; i++){
            resultado[i] = pila.pop();
        }

        return resultado;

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

    private void imprimirCaso(
        String etiqueta,
        int[] inicial,
        int k,
        int[] ext,
        Deque<Integer> pilaFin
    ){
        System.out.println(
            etiqueta
            + "| Pila inicial: " + formatearArreglo(inicial)
            + "; k = " + k
            + "-> Retorno: " + formatearArreglo(ext)
            + "; Estado Final: " + formatearPila(pilaFin)
        );
    }

    private String formatearArreglo(int[] arre){
        StringBuilder sb = new StringBuilder("[");
        for(int i = 0; i < arre.length; i++){
            sb.append(arre[i]);
            if (i < arre.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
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
