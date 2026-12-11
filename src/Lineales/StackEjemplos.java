package Lineales;

import java.util.Stack;

import models.Person;

public class StackEjemplos {
    public StackEjemplos(){
        runEjemplo1();
        System.out.println("---------------------");
        runEjemplo2();
        System.out.println("---------------------");
        runEjemplo3();
        System.out.println("---------------------");
        runEjemplo4();
    }

    private void runEjemplo4() {
        System.out.println("Ejemplo 4\t -> Validador ");
        // (a+b) -> TRUE
        // (a+b} -> FALSE
        // [a+b) -> FALSE
        // {(a) + (a+b)} -> TRUE
        // {(a) + (a+b)] -> FALSE
        // ([a] + {a+b}) -> TRUE
        // ([a + {a+b}) -> FALSE

        // Ejemplo prueba inicial
        String c = "()[]";
        // Guarda solo los simbolos de apertura, 
        Stack<Character> stack = new Stack<>();

        // Recorre toda la cadena de tipo carácter
        // Con el c.toCharArray convierto una cadena de texto a un arreglo de caracteres
        for (char ch : c.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                // Guarda en la pila cualquier simbolo de apertura
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                // Pila vacia al encontrar un cierre
                // Cuando esta vacio, pero solo hay uno de cierre sin apertura previa
                // -> invalido (FALSE)
                if (stack.isEmpty()) {
                    System.out.println("Valido -> FALSE");
                    return;
                }
                // Saca la ultima apertura para comprobar si coincide con el cierre actual
                char apt = stack.pop();
                if ((apt == '(' && ch != ')')
                        || (apt == '[' && ch != ']')
                        || (apt == '{' && ch != '}')) {
                    System.out.println("Valido -> FALSE");
                    return;
                }
            }
        }
        // Pila vacia al acabar toda la cadena
        // Con un condicional ternario, pregunto:
        // Si está vacio -> SI está balanceado -> Válido (TRUE)
        // SI está lleno -> NO está balanceado -> Inválido (FALSE)
        System.out.println("Valido -> " + (stack.isEmpty() ? "Expresion Verdadera" : "Expresion Falsa"));
    




    }
    
    private void runEjemplo3(){
        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t" + stack);
        System.out.println("----------------------------");
        Person p = stack.pop();//Saque a Juan
        stack.pop();//Saque a Pedro
        System.out.println(stack.pop());//Muestro y saco a Ana

        Person p2 = stack.peek();// Guarda el arreglo modificado

        stack.push(p); //manda el elemento Juan q se guardo en p al arreglo 
        // p2 que tiene solo 2 pasa 3 porque 2+1(p) = 3.

        System.out.println("Tamanio\t" + stack.size());//muestra el tamaño total 3.
         


    }
    private void runEjemplo2(){
        System.out.println("E2 -> Stack");

        Stack<Integer> stack = new Stack<>();
        /*
        Una pila generico, nos perimte tener un arreglo de 
        cualquier tipo de objetos
        */
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());//muestra la ultima poscision
        System.out.println("Tamanio\t" + stack.size());//muestra el tamaño total la pila
        System.out.println("Tope\t" + stack.pop()); //muestra y elimina ultima poscision
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t" + stack);
        
    }

    private void runEjemplo1(){
        System.out.println("E1 - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;
        stack[size++]= 10;
        /*
        el size primero guarda y despues actualiza (++) entonces: size = 0
        stack[0] = 10
        ++
        stack[1] = 20
        ++
        stack[2] = 30
        ++
        stack[3] = ??

        */
        stack[size++]= 20;
        stack[size++]= 30;

        //Peek
        System.out.println("Top" + stack[size - 1]);
        // se le resta al final por q no se ejecuta el size primero 
        // sino que hace la resta y despues saca el ultimo lugar

        //Pop
        int value = stack[--size];
        // para que no haya desbordmaiento por q size termino en una poscion donde no hay dato 
        // se le coje el ultimo restandole -- al inicio de size

        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack[size - 1]);
        System.out.println("Tamanio -> " + size);
        System.out.println("Tamanio ->" + stack.length);

    }

}
