package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public String reverse(String txto){
        if (txto == null) {
            //Comando para detectar error de ingreso no permitido dado por mismo IDE
            throw new IllegalArgumentException("Cadena no puede dar nula");  
        }
        // Instanciamos una pila con principio LIFO gracias al Deque
        Deque<Character> pila = new ArrayDeque<>();

        // Bucle que recorre el texto desde el indice 0 hasta el ultimo caracter
        for(int i = 0; i < txto.length(); i++){
            char act = txto.charAt(i);
            if (act > 127) {
                throw new IllegalArgumentException
                ("Solo se permiten caracteres ASCII, no permitido:" + act);

            }
            pila.push(act);
        }
        StringBuilder resultado = new StringBuilder(txto.length());
        //StringBuilder clase con metodos propios dados para coger atajos dentro de sus metodos
        //proyectados en su objeto.

        //Bucle while que mientras la pila tenga elementos extrae 
        // el que esta arriba agregandolo al resultado que sale en orden LIFO 
        while(!pila.isEmpty()){
            resultado.append(pila.pop());
        }
        //Convierte el Builder en un String normal para poder ejecutar
        return resultado.toString();
        
    }

    private void imprimirResultado(String original, String invertida){
        System.out.println("Entrada: " + original + "-> Salida final: " + invertida);
    }

    public void run(){
        System.out.println("Ejercicio 3.02: Inver. Caract");

        String[] entradas = {
            "Java",
            "a b",
            "",
            "Hola 2026" //Prueba adi.

        };

        for (String entra : entradas){
            String inver = reverse(entra);
            imprimirResultado(entra, inver);

        }
    }
}
