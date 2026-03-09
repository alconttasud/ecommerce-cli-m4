package com.ecommerce.ui;

import java.util.Scanner;

public class Consola {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {

            System.out.println("==== MENU PRINCIPAL ====");
            System.out.println("1) ADMIN");
            System.out.println("2) USUARIO");
            System.out.println("0) SALIR");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Modo ADMIN");
                    break;

                case 2:
                    System.out.println("Modo USUARIO");
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        scanner.close();
    }
}
