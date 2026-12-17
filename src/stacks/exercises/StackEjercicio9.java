package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio9 {
    public void run(){
        System.out.println("Ejercicio 3.09: Pila con consulta de minimo.");

        //Caso N1: push 5, push 2, push 2, pop, min -> pop = 2; min = 2
        PilaMinima pl1 = new PilaMinima();
        pl1.push(5);
        pl1.push(2);
        pl1.push(2);
        System.out.println("Caso N1 -> pop = " + pl1.pop() + "; min = " + pl1.min());

        //Caso N2: push 4, push 1, pop, min -> pop = 1; min = 4
        PilaMinima pl2 = new PilaMinima();
        pl1.push(4);
        pl1.push(1);
        System.out.println("Caso N2 -> pop = " + pl2.pop() + "; min = " + pl2.min());

        //Caso N3 Ad: Pila vacia rechaza pop y min.
        PilaMinima pl3 = new PilaMinima();
        try{
            pl3.min();
        } catch (IllegalStateException e){
            System.out.println("Caso N3 -> min() rechazado: " + e.getMessage());
        }
    }
    public static class PilaMinima {
    private final Deque<Integer> datos = new ArrayDeque<>();
    private final Deque<Integer> minims = new ArrayDeque<>();
    
    public void push(int x){
        datos.push(x);
        //condicional donde con el <= se permite minimos repetidos
        if (minims.isEmpty() || x <= minims.peek()) {
            minims.push(x);
        }
    }

    public int pop(){
        if (datos.isEmpty()){
            throw new IllegalStateException("Pila vacia");
        }
        int sacado = datos.pop();
        if (sacado == minims.peek()) {
            minims.pop();
        }
        return sacado;
    }
    
    public int top(){
        if (datos.isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        }
        return datos.peek();
    }

    public int min(){
        if (minims.isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        }
        return minims.peek();
    }
}
}


