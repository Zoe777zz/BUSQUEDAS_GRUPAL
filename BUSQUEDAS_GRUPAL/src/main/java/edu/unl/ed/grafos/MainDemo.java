package edu.unl.ed.grafos;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class MainDemo {

    public static void main(String[] args) {


        String[] rutasGrafos = {
                "Archivos/g_nodirigido_matriz.txt",
                "Archivos/g_dirigido_matriz.txt",


        };

        Scanner scanner = new Scanner(System.in);

        try {
            for (int i = 0; i < rutasGrafos.length; i++) {
                String ruta = rutasGrafos[i];

                System.out.println("\n============================================================");
                System.out.printf("Mostrando grafo %d de %d: %s%n",
                        i + 1, rutasGrafos.length, ruta);
                System.out.println("============================================================");

                Grafo grafo = CargadorGrafo.desdeMatrizAdyacencia(ruta);

                imprimirResumenGrafo(grafo, ruta, 0);

                if (i < rutasGrafos.length - 1) {
                    System.out.println("\nPulsa ENTER para ver el siguiente grafo...");
                    scanner.nextLine();
                } else {
                    System.out.println("\n No hay más grafos. Fin del análisis.");
                }
            }

        } catch (IOException e) {
            System.err.println(" Error leyendo archivo: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println(" Error en datos: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }


    private static void imprimirResumenGrafo(Grafo grafo, String rutaArchivo, int verticeOrigen) {
        String tipoGrafo = grafo.esDirigido() ? "✓ DIRIGIDO" : "✓ NO DIRIGIDO";

        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                        ANÁLISIS DE GRAFO                       ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");

        System.out.println("\n📋 INFORMACIÓN GENERAL:");
        System.out.println("  ├─ Tipo de grafo         : " + tipoGrafo);
        System.out.println("  ├─ Archivo               : " + rutaArchivo);
        System.out.println("  ├─ Cantidad de vértices  : " + grafo.getCantidadVertices());
        System.out.println("  └─ Vértice de origen     : " + (verticeOrigen + 1));

        System.out.println("\n\n┌─ RECORRIDO POR ANCHURA (BFS) ───────────────────────────────────┐");
        ResultadoBfs resultadoBfs = grafo.recorridoBfs(verticeOrigen);

        System.out.println("│");
        System.out.println("│   Orden de visita en anchura:");
        System.out.println("│     " + listaVerticesHumano(resultadoBfs.ordenVisitaAnchura));

        System.out.println("│");
        System.out.println("│   Distancia mínima desde vértice " + (verticeOrigen + 1) + ":");
        System.out.println("│     " + arregloComoTexto(resultadoBfs.distanciaMinimaDesdeOrigen));

        System.out.println("│");
        System.out.println("│   Padre en el árbol BFS:");
        System.out.println("│     " + arregloPadresHumano(resultadoBfs.padreEnArbolBfs));

        System.out.println("│");
        System.out.println("└─────────────────────────────────────────────────────────────────┘");

        System.out.println("\n┌─ RECORRIDO POR PROFUNDIDAD (DFS) ──────────────────────────────────┐");
        ResultadoDfs resultadoDfs = grafo.recorridoDfs(verticeOrigen);

        System.out.println("│");
        System.out.println("│   Orden de visita en profundidad:");
        System.out.println("│     " + listaVerticesHumano(resultadoDfs.ordenVisitaProfundidad));

        System.out.println("│");
        System.out.println("└─────────────────────────────────────────────────────────────────┘");

        System.out.println("\n┌─ COMPONENTES / CONJUNTOS ALCANZABLES ──────────────────────────────┐");
        List<List<Integer>> componentes = grafo.obtenerComponentes();

        System.out.println("│");
        System.out.printf("│   Total de componentes: %d%n", componentes.size());
        System.out.println("│");

        for (int i = 0; i < componentes.size(); i++) {
            System.out.printf("│  ├─ Componente %d: %s%n",
                    i + 1,
                    listaVerticesHumano(componentes.get(i)));
        }

        System.out.println("│");
        System.out.println("└─────────────────────────────────────────────────────────────────┘");

        System.out.println("\n┌─ DETECCIÓN DE CICLOS ──────────────────────────────────────────────┐");
        System.out.println("│");

        String resultadoCiclo;
        if (!grafo.esDirigido()) {
            resultadoCiclo = grafo.tieneCicloNoDirigido() ? "✓ SÍ, tiene ciclo" : "✗ NO tiene ciclo";
            System.out.println("│  Grafo NO DIRIGIDO: " + resultadoCiclo);
        } else {
            resultadoCiclo = grafo.tieneCicloDirigido() ? "✓ SÍ, tiene ciclo" : "✗ NO tiene ciclo";
            System.out.println("│  Grafo DIRIGIDO: " + resultadoCiclo);
        }

        System.out.println("│");
        System.out.println("└─────────────────────────────────────────────────────────────────┘");
    }

    private static String listaVerticesHumano(List<Integer> lista) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < lista.size(); i++) {
            int vertice = lista.get(i) + 1;
            sb.append(vertice);
            if (i < lista.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String arregloPadresHumano(int[] arreglo) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arreglo.length; i++) {
            int valor = arreglo[i];
            if (valor == -1) {
                sb.append("-1");
            } else {
                sb.append(valor + 1);
            }
            if (i < arreglo.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private static String arregloComoTexto(int[] arreglo) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arreglo.length; i++) {
            sb.append(arreglo[i]);
            if (i < arreglo.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
//741
