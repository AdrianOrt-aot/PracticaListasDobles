package ListasDobles;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListaDoble lista = new ListaDoble();

        int opcion;
        int dato;
        int pos;

        do {
            System.out.println("\n===== LISTA DOBLEMENTE LIGADA =====");
            System.out.println("1. Insertar al inicio");
            System.out.println("2. Insertar al final");
            System.out.println("3. Insertar en posicion");
            System.out.println("4. Insertar de manera ordenada");
            System.out.println("5. Eliminar al inicio");
            System.out.println("6. Eliminar al final");
            System.out.println("7. Eliminar en posicion");
            System.out.println("8. Eliminar por valor");
            System.out.println("9. Buscar un valor");
            System.out.println("10. Imprimir hacia adelante");
            System.out.println("11. Imprimir hacia atras");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opcion: ");

            opcion = sc.nextInt();

            try {
                switch (opcion) {

                    case 1:
                        System.out.print("Ingresa el dato: ");
                        dato = sc.nextInt();

                        lista.insertarAlInicio(dato);
                        System.out.println("Dato insertado correctamente.");
                        break;

                    case 2:
                        System.out.print("Ingresa el dato: ");
                        dato = sc.nextInt();

                        lista.insertarAlFinal(dato);
                        System.out.println("Dato insertado correctamente.");
                        break;

                    case 3:
                        System.out.print("Ingresa la posicion: ");
                        pos = sc.nextInt();

                        System.out.print("Ingresa el dato: ");
                        dato = sc.nextInt();

                        lista.insertarEnPosicion(pos, dato);
                        System.out.println("Dato insertado correctamente.");
                        break;

                    case 4:
                        System.out.print("Ingresa el dato: ");
                        dato = sc.nextInt();

                        lista.insertarOrdenado(dato);
                        System.out.println("Dato insertado correctamente.");
                        break;

                    case 5:
                        if (lista.eliminarAlInicio())
                            System.out.println("Primer nodo eliminado.");
                        break;

                    case 6:
                        if (lista.eliminarAlFinal())
                            System.out.println("Ultimo nodo eliminado.");
                        break;

                    case 7:
                        System.out.print("Ingresa la posicion: ");
                        pos = sc.nextInt();

                        lista.eliminarEnPosicion(pos);
                        System.out.println("Nodo eliminado correctamente.");
                        break;

                    case 8:
                        System.out.print("Ingresa el dato a eliminar: ");
                        dato = sc.nextInt();

                        if (lista.eliminarPorValor(dato))
                            System.out.println("Dato eliminado correctamente.");
                        else
                            System.out.println("El dato no existe.");
                        break;

                    case 9:
                        System.out.print("Ingresa el dato a buscar: ");
                        dato = sc.nextInt();

                        if (lista.buscar(dato))
                            System.out.println("El dato existe en la lista.");
                        else
                            System.out.println("El dato no existe.");
                        break;

                    case 10:
                        System.out.println("Lista hacia adelante:");
                        lista.imprimirAdelante();
                        break;

                    case 11:
                        System.out.println("Lista hacia atras:");
                        lista.imprimirAtras();
                        break;

                    case 0:
                        System.out.println("Programa finalizado.");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                        break;
                }

            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 0);

        sc.close();
    }
}