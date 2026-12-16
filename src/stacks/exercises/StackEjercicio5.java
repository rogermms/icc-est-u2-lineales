package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    //Metodo publico para ejecutar el codigo con run() con datos de tabla (13, 8, 0) mas un caso Ad.
    public void run(){
        System.out.println("Ejercicio 3.05: Extracc de ultimos k elemen.");
        int[] entradas = {13, 8, 0, 25}; //25 es caso Ad.

        for(int numero : entradas){
            String bina = decimalABinario(numero);
            imprimirResultado(numero, bina);
        }
    }

    //Convertir un entero no negativo (sin caso de < 0) a binario usando pila.
    public String decimalABinario(int numero){
        //Valida que el num no sea neg.
        if (numero < 0) {
            throw new IllegalArgumentException("El numero debe ser no neg");    
        }

        // Si da cero automaticamente se conoce que su dato es 0.
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> residuos = new ArrayDeque<>();
        int act = numero;

        while (act > 0) {
            int residuo = act % 2; //Calculo para obtener bit (0 o 1)
            residuos.push(residuo); //Apila el residuo
            act = act/2; //Avanza al siguiente cociente
        }

        StringBuilder bina = new StringBuilder();

        //While que desapila los residuos en orden LIFO para formar el binario
        while (!residuos.isEmpty()) {
            bina.append(residuos.pop());
        }

        return bina.toString();
    }

    //Este metodo separa la presentacion de la logica, imprimiendo solo cuando se pide.
    private void imprimirResultado(int entra, String sali){
        System.out.println("Entrada: " + entra + "-> Salida: " + sali);
    }

}
