/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 *
 * @author Brandon
 */

public class GestorArchivos {
    private String rutaDirectorio;
    public GestorArchivos(String rutaDirectorio) {
        this.rutaDirectorio = rutaDirectorio;
    }

    public boolean procesarArchivos() {
    try {
        File carpeta = new File(rutaDirectorio);
        if (!carpeta.exists() || !carpeta.isDirectory()) {
            System.out.println("El directorio no existe o no es valido.");
            return false;
        }

        File[] archivos = carpeta.listFiles((dir, name) -> name.endsWith(".csv"));
        if (archivos == null || archivos.length == 0) {
            System.out.println("️ No se encontraron archivos CSV en el directorio.");
            return false;
        }

        System.out.println("Archivos detectados:");
        for (File f : archivos) System.out.println(" - " + f.getName());

        Set<String> entidades = listarEntidades(archivos);
        System.out.println("\nEntidades encontradas: " + entidades);

        for (String entidad : entidades) {
            combinarEntidad(entidad, archivos);
        }

        return true; 

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


    private Set<String> listarEntidades(File[] archivos) {
        Set<String> entidades = new HashSet<>();
        for (File archivo : archivos) {
            String nombre = archivo.getName();
            if (nombre.contains("_")) {
                entidades.add(nombre.substring(0, nombre.indexOf("_")));
            }
        }
        return entidades;
    }

    private void combinarEntidad(String entidad, File[] archivos) {
        List<String> lineasTotales = new ArrayList<>();

        for (File archivo : archivos) {
            if (archivo.getName().startsWith(entidad + "_")) {
                try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                    String linea;
                    while ((linea = br.readLine()) != null) {
                        lineasTotales.add(linea.trim());
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        // Eliminar duplicados y ordenar
        List<String> unicas = lineasTotales.stream()
                                           .distinct()
                                           .sorted()
                                           .collect(Collectors.toList());

        File salidaDir = new File("salida");
        if (!salidaDir.exists()) salidaDir.mkdirs();

        String archivoSalida = "salida/" + entidad + "_rec.csv";
        try (PrintWriter pw = new PrintWriter(new FileWriter(archivoSalida))) {
            for (String linea : unicas) {
                pw.println(linea);
            }
            System.out.println(" Archivo combinado generado: " + archivoSalida);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
