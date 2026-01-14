

import java.util.Scanner;
import java.util.ArrayList;

public class pilaAvanzado {

    static ArrayList<Integer> pila = new ArrayList<Integer>();
    //static int[] pila = new int[10];  // Aquí guardamos los números
    static int cima = -1;             // Indica la última posición usada
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            if (opcion == 1) {
                apilar(sc);
            } else if (opcion == 2) {
                desapilar();
            } else if (opcion == 3) {
                mostrarPrimero();
            } else if (opcion == 4) {
                mostrarUltimo();
            } else if (opcion == 5) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        sc.close();
    }

    // ===================== MENÚ ======================
    static void mostrarMenu() {
        System.out.println("\n--- MENÚ PILA ---");
        System.out.println("1. Apilar número");
        System.out.println("2. Desapilar número");
        System.out.println("3. Mostrar último insertado");
        System.out.println("4. Mostrar primer insertado");
        System.out.println("5. Salir");
        System.out.print("Elige una opción: ");
    }

    // ===================== 1. APILAR ======================
    static void apilar(Scanner sc) {
//        if (cima == pila.length - 1) {
//            System.out.println("La pila está llena.");
//            return;
//        }

        System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        cima++;               // Subimos la cima
//        pila[cima] = numero;  // Guardamos el número
          pila.add(numero);

       
        System.out.println("Número apilado correctamente.");
    }

    // ===================== 2. DESAPILAR ======================
    static void desapilar() {
        if (cima == -1) {
            System.out.println("La pila está vacía.");
        } else {
//            System.out.println("Se desapiló: " + pila[cima]);
              System.out.println("Se desapiló" + pila.get(cima));
              pila.remove(cima);
              cima--;  // Bajar la cima elimina el último insertado
        }
    }

    // ===================== 3. MOSTRAR PRIMERO ======================
    static void mostrarPrimero() {
        if (cima == -1) {
            System.out.println("La pila está vacía.");
        } else {
//            System.out.println("Último insertado: " + pila[cima]);
              System.out.println("Último insertado: " + pila.get(cima) );
        }
    }

    // ===================== 4. MOSTRAR ÚLTIMO ======================
    static void mostrarUltimo() {
        if (cima == -1) {
            System.out.println("La pila está vacía.");
        } else {
//            System.out.println("Primer insertado: " + pila[0]);
              System.out.println("Primer insertado: " + pila.get(0));
        }
    }
}
