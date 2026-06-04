import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PilaListaEnlazada pila = new PilaListaEnlazada();
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        System.out.println("PILA LISTA ENLAZADA");

        while (opcion != 4) {
            System.out.println("\n      MENÚ");
            System.out.println("1. Apilar");
            System.out.println("2. Desapilar");
            System.out.println("3. Ver Tope");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Introduce el valor: ");
                    int numero = sc.nextInt();
                    pila.apilar(numero);
                    break;

                case 2:
                    int valorDesapilado = pila.desapilar();
                    if (valorDesapilado != -1) {
                        System.out.println("Valor desapilado: " + valorDesapilado);
                    }
                    break;

                case 3:
                    int tope = pila.verTope();
                    if (tope != -1) {
                        System.out.println("Valor actual en la cima: " + tope);
                    }
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        }
        sc.close();
    }
}
