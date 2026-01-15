package edu.unl.ed.grafos;

import java.util.List;

public class ResultadoBfs {

    public final List<Integer> ordenVisitaAnchura;
    public final int[] distanciaMinimaDesdeOrigen;
    public final int[] padreEnArbolBfs;

    public ResultadoBfs(List<Integer> ordenVisitaAnchura,
                        int[] distanciaMinimaDesdeOrigen,
                        int[] padreEnArbolBfs) {
        this.ordenVisitaAnchura = ordenVisitaAnchura;
        this.distanciaMinimaDesdeOrigen = distanciaMinimaDesdeOrigen;
        this.padreEnArbolBfs = padreEnArbolBfs;
    }
}
