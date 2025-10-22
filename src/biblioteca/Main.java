package biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" BIENVENIDOS AL SISTEMA DE BIBLIOTECA ");
        System.out.println("1. SALIR ");
        System.out.println("SELECCIONE UNA OPCION: ");
        try {
            int opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println("SALIENDO");
            } else {
                System.out.println("OPCION NO VALIDA");
            }
        }catch (java.util.InputMismatchException ex) {
            System.out.println("ERROR: INGRESE UN NUMERO VALIDO.");
        }
        sc.close();
    }
}
