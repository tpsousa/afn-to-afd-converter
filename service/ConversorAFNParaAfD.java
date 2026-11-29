package service;

import models.Automato;
import models.EstadoAFD;

import java.util.*;

public class ConversorAFNParaAfD {

    public record Resultado(Automato afd, List<EstadoAFD> estados) {}

    public Resultado converter(Automato afn) {
        if (afn.getEstadoInicial() == null) {
            throw new IllegalArgumentException("AFN sem estado inicial");
        }

        Automato afd = new Automato();
        afn.getAlfabeto().forEach(afd::adicionarSimbolo);

        List<EstadoAFD> estados = new ArrayList<>();
        Map<Set<Integer>, Integer> ids = new HashMap<>();
        Queue<Set<Integer>> fila = new ArrayDeque<>();

        Set<Integer> inicial = Set.of(afn.getEstadoInicial());
        registrarEstado(inicial, afn, afd, estados, ids, fila);
        afd.definirEstadoInicial(ids.get(inicial));

        while (!fila.isEmpty()) {
            Set<Integer> atual = fila.poll();

            for (char simbolo : afn.getAlfabeto()) {
                Set<Integer> destino = calcularTransicao(afn, atual, simbolo);

                if (!ids.containsKey(destino)) {
                    registrarEstado(destino, afn, afd, estados, ids, fila);
                }

                afd.adicionarTransicao(ids.get(atual), simbolo, ids.get(destino));
            }
        }

        return new Resultado(afd, estados);
    }

    private void registrarEstado(Set<Integer> conjunto, Automato afn, Automato afd,
                                 List<EstadoAFD> estados, Map<Set<Integer>, Integer> ids,
                                 Queue<Set<Integer>> fila) {
        int id = ids.size();
        ids.put(conjunto, id);
        estados.add(new EstadoAFD(id, conjunto));
        fila.add(conjunto);

        afd.adicionarEstado(id);
        if (ehFinal(afn, conjunto)) {
            afd.adicionarEstadoFinal(id);
        }
    }

    private Set<Integer> calcularTransicao(Automato afn, Set<Integer> origem, char simbolo) {
        Set<Integer> destino = new HashSet<>();
        for (int estado : origem) {
            destino.addAll(afn.obterDestino(estado, simbolo));
        }
        return destino;
    }

    private boolean ehFinal(Automato afn, Set<Integer> conjunto) {
        // disjoint = true quando NÃO há elemento em comum
        return !Collections.disjoint(conjunto, afn.getEstadosFinais());
    }
}