package stacks.exercises;
import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    // Logica de Procesamiento
    //Implementar un registro de enteros
    public static class RegistroEnteros {

        // Pila LIFO
        private final Deque<Integer> pila = new ArrayDeque<>();

        //Insertar un numero en el tope
        public void push(int valor){
            pila.push(valor);
        }

        // Consultar el ultimo valor sin sacarlo
        public String peek() {
            if(pila.isEmpty()){
                return "Pila vacía";
            }
            return String.valueOf(pila.peek());
        }

        // Retirar el ultimo valor
        public String pop() {
            if(pila.isEmpty()) {
                return "Pila vacía";
            }
            return String.valueOf(pila.pop());
        }

        // Mostrar el tamaño final
        public int size() {
            return pila.size();
        }

    }

    // Instrucciones para imprimir resultados
    public void run(){
        System.out.println("--- 3.01 -> Registro de Enteros");

        // Caso 1
        RegistroEnteros registro1 = new RegistroEnteros();
        registro1.push(4);
        registro1.push(7);
        String c1Peek = registro1.peek();
        String c1Pop = registro1.pop();
        int c1Size = registro1.size();

        System.out.println("Caso 1 :\t" + c1Peek + ",\t" + c1Pop + ",\t" + c1Size
            + " | Tamaño final :\t" + registro1.size());

        // Caso 2
        RegistroEnteros registro2 = new RegistroEnteros();
        String c2Pop = registro2.pop();
        String c2Peek = registro2.peek();

        System.out.println("Caso 2 :\t" + c2Pop + ",\t" + c2Peek
            + " | Tamaño final :\t" + registro2.size());

        // Caso 3 (extra)
        RegistroEnteros registro3 = new RegistroEnteros();
        registro3.push(10);
        registro3.push(20);
        String c3Pop = registro3.pop();
        registro3.push(30);
        String c3Peek = registro3.peek();

        System.out.println("Caso 3 (extra) :\t" + c3Pop + ",\t" + c3Peek
            + " | Tamaño final :\t" + registro3.size());

    }
    
}
