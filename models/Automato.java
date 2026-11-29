package models;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class Automato {

    private final Set<Integer> estados = new HashSet<>();
    private final Set<Character> alfabeto = new HashSet<>();
    private Integer estadoInicial;
    private final Set<Integer> estadosFinais = new HashSet<>();
    private final Map<Integer, Map<Character, Set<Integer>>> transicoes = new HashMap<>();

    public void adicionarEstado(int estado) {
        estados.add(estado);
    }

    public void adicionarSimbolo(char simbolo) {
        alfabeto.add(simbolo);
    }

    public void definirEstadoInicial(int estado) {
        validarEstado(estado);
        estadoInicial = estado;
    }

    public void adicionarEstadoFinal(int estado) {
        validarEstado(estado);
        estadosFinais.add(estado);
    }

    public void adicionarTransicao(int origem, char simbolo, int destino) {
        validarEstado(origem);
        validarEstado(destino);
        if (!alfabeto.contains(simbolo)) {
            throw new IllegalArgumentException("Símbolo inexistente: " + simbolo);
        }

        transicoes
                .computeIfAbsent(origem, k -> new HashMap<>())
                .computeIfAbsent(simbolo, k -> new HashSet<>())
                .add(destino);
    }

    public Set<Integer> obterDestino(int estado, char simbolo) {
        return transicoes
                .getOrDefault(estado, Map.of())
                .getOrDefault(simbolo, Set.of());
    }

    private void validarEstado(int estado) {
        if (!estados.contains(estado)) {
            throw new IllegalArgumentException("Estado inexistente: " + estado);
        }
    }

    public Set<Integer> getEstados() {
        return estados;
    }

    public Set<Character> getAlfabeto() {
        return alfabeto;
    }

    public Integer getEstadoInicial() {
        return estadoInicial;
    }

    public Set<Integer> getEstadosFinais() {
        return estadosFinais;
    }

    public Map<Integer, Map<Character, Set<Integer>>> getTransicoes() {
        return transicoes;
    }
}