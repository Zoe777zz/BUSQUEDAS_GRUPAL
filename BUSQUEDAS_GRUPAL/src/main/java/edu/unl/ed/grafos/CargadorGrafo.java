package edu.unl.ed.grafos;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CargadorGrafo {

    public static Grafo desdeMatrizAdyacencia(String rutaArchivo) throws IOException {
        List<int[]> filas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) continue;
                String[] partes = linea.split("\\s+");
                int[] fila = new int[partes.length];
                for (int i = 0; i < partes.length; i++) {
                    fila[i] = Integer.parseInt(partes[i]);
                }
                filas.add(fila);
            }
        }

        if (filas.isEmpty()) {
            throw new IllegalArgumentException("Archivo vacío: " + rutaArchivo);
        }

        int cantidadFilas = filas.size();
        int cantidadColumnas = filas.get(0).length;

        if (cantidadFilas != cantidadColumnas) {
            throw new IllegalArgumentException(
                    "La matriz debe ser cuadrada (n x n). Leída: "
                            + cantidadFilas + "x" + cantidadColumnas
            );
        }

        int n = cantidadFilas;

        // Detectar si es dirigido (matriz no simétrica)
        boolean esDirigido = false;
        for (int i = 0; i < n && !esDirigido; i++) {
            for (int j = 0; j < n && !esDirigido; j++) {
                if (filas.get(i)[j] != filas.get(j)[i]) {
                    esDirigido = true;
                }
            }
        }

        Grafo grafo = new Grafo(n, esDirigido);

        for (int i = 0; i < n; i++) {
            int[] fila = filas.get(i);
            for (int j = 0; j < n; j++) {
                if (fila[j] == 1) {
                    if (esDirigido) {
                        grafo.agregarArista(i, j);
                    } else {
                        if (i <= j) {
                            grafo.agregarArista(i, j);
                        }
                    }
                }
            }
        }

        return grafo;
    }
}
