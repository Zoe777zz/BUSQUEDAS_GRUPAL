package edu.unl.ed.grafos;

import java.util.*;

public class Grafo {

    private int cantidadVertices;
    private boolean esDirigido;
    private List<List<Integer>> listaAdyacencia;

    public Grafo(int cantidadVertices, boolean esDirigido) {
        this.cantidadVertices = cantidadVertices;
        this.esDirigido = esDirigido;
        this.listaAdyacencia = new ArrayList<>();
        for (int i = 0; i < cantidadVertices; i++) {
            listaAdyacencia.add(new ArrayList<>());
        }
    }

    public int getCantidadVertices() {
        return cantidadVertices;
    }

    public boolean esDirigido() {
        return esDirigido;
    }

    public List<List<Integer>> getListaAdyacencia() {
        return listaAdyacencia;
    }

    public void agregarArista(int origen, int destino) {
        listaAdyacencia.get(origen).add(destino);
        if (!esDirigido) {
            listaAdyacencia.get(destino).add(origen);
        }
    }

    // ====== BFS ======
    public ResultadoBfs recorridoBfs(int origen) {
        int[] distanciaMinimaDesdeOrigen = new int[cantidadVertices];
        int[] padreEnArbolBfs = new int[cantidadVertices];
        Arrays.fill(distanciaMinimaDesdeOrigen, -1);
        Arrays.fill(padreEnArbolBfs, -1);

        List<Integer> ordenVisitaAnchura = new ArrayList<>();
        Queue<Integer> cola = new ArrayDeque<>();

        distanciaMinimaDesdeOrigen[origen] = 0;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int u = cola.poll();
            ordenVisitaAnchura.add(u);

            for (int v : listaAdyacencia.get(u)) {
                if (distanciaMinimaDesdeOrigen[v] == -1) {
                    distanciaMinimaDesdeOrigen[v] = distanciaMinimaDesdeOrigen[u] + 1;
                    padreEnArbolBfs[v] = u;
                    cola.add(v);
                }
            }
        }

        return new ResultadoBfs(ordenVisitaAnchura,
                distanciaMinimaDesdeOrigen,
                padreEnArbolBfs);
    }

    // ====== DFS ======
    public ResultadoDfs recorridoDfs(int origen) {
        boolean[] visitado = new boolean[cantidadVertices];
        List<Integer> ordenVisitaProfundidad = new ArrayList<>();
        dfsRecursivo(origen, visitado, ordenVisitaProfundidad);
        return new ResultadoDfs(ordenVisitaProfundidad);
    }

    private void dfsRecursivo(int u, boolean[] visitado, List<Integer> ordenVisitaProfundidad) {
        visitado[u] = true;
        ordenVisitaProfundidad.add(u);
        for (int v : listaAdyacencia.get(u)) {
            if (!visitado[v]) {
                dfsRecursivo(v, visitado, ordenVisitaProfundidad);
            }
        }
    }

    // ====== Componentes conexas / alcanzables ======
    public List<List<Integer>> obtenerComponentes() {
        boolean[] visitado = new boolean[cantidadVertices];
        List<List<Integer>> componentes = new ArrayList<>();

        for (int i = 0; i < cantidadVertices; i++) {
            if (!visitado[i]) {
                List<Integer> componente = new ArrayList<>();
                dfsComponente(i, visitado, componente);
                componentes.add(componente);
            }
        }
        return componentes;
    }

    private void dfsComponente(int u, boolean[] visitado, List<Integer> componente) {
        visitado[u] = true;
        componente.add(u);
        for (int v : listaAdyacencia.get(u)) {
            if (!visitado[v]) {
                dfsComponente(v, visitado, componente);
            }
        }
    }

    // ====== Ciclo en no dirigido ======
    public boolean tieneCicloNoDirigido() {
        boolean[] visitado = new boolean[cantidadVertices];
        for (int i = 0; i < cantidadVertices; i++) {
            if (!visitado[i]) {
                if (tieneCicloNoDirigidoDfs(i, -1, visitado)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean tieneCicloNoDirigidoDfs(int u, int padre, boolean[] visitado) {
        visitado[u] = true;
        for (int v : listaAdyacencia.get(u)) {
            if (!visitado[v]) {
                if (tieneCicloNoDirigidoDfs(v, u, visitado)) return true;
            } else if (v != padre) {
                return true;
            }
        }
        return false;
    }

    // ====== Ciclo en dirigido ======
    public boolean tieneCicloDirigido() {
        int[] color = new int[cantidadVertices]; // 0=blanco,1=gris,2=negro
        for (int i = 0; i < cantidadVertices; i++) {
            if (color[i] == 0) {
                if (tieneCicloDirigidoDfs(i, color)) return true;
            }
        }
        return false;
    }

    private boolean tieneCicloDirigidoDfs(int u, int[] color) {
        color[u] = 1; // gris
        for (int v : listaAdyacencia.get(u)) {
            if (color[v] == 0) {
                if (tieneCicloDirigidoDfs(v, color)) return true;
            } else if (color[v] == 1) {
                return true;
            }
        }
        color[u] = 2; // negro
        return false;
    }
}
