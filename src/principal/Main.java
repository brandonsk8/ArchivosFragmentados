package principal;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Brandon
 */


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== ARCHIVOS FRAGMENTADOS ===");

        while (true) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Procesar carpeta de archivos CSV");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.print("\nIngrese la ruta de la carpeta con los CSV (ejemplo: C:\\Users\\Brandon\\Documents\\ArchivosFragmentados\\archivos):\n> ");
                    String ruta = sc.nextLine().trim();

                     if (ruta.isEmpty()) {
                    System.out.println(" No ingreso ninguna ruta. Operación cancelada.");
                    break; 
                    }
                    GestorArchivos gestor = new GestorArchivos(ruta);
                    gestor.procesarArchivos();

                    System.out.println("\nProceso finalizado. Los archivos corregidos se guardaron en la carpeta 'salida'.");
                    break;

                case "2":
                    System.out.println("Programa finalizado.");
                    sc.close();
                    return;

                default:
                    System.out.println("  Opcion no valida. Intente de nuevo.");
            }
        }
    }
}

