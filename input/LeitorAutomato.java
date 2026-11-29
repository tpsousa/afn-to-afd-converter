package input;

import models.Automato;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class LeitorAutomato {

    private final Scanner scanner;

    public LeitorAutomato(Scanner scanner) {
        this.scanner = scanner;
    }

    public Automato ler() {
        Automato afn = new Automato();

        perguntar("Quantidade de estados: ", linha -> {
            int quantidade = Integer.parseInt(linha);
            if (quantidade <= 0) {
                throw new IllegalArgumentException("Informe um número maior que zero");
            }
            for (int i = 0; i < quantidade; i++) {
                afn.adicionarEstado(i);
            }
        });

        perguntar("Alfabeto (ex: ab): ", linha -> {
            String simbolos = linha.replaceAll("[\\s,]", "");
            if (simbolos.isEmpty()) {
                throw new IllegalArgumentException("O alfabeto está vazio");
            }
            for (char simbolo : simbolos.toCharArray()) {
                afn.adicionarSimbolo(simbolo);
            }
        });

        perguntar("Estado inicial: ",
                linha -> afn.definirEstadoInicial(Integer.parseInt(linha)));

        perguntar("Estados finais, separados por espaço (Enter se não houver): ",
                linha -> lerEstadosFinais(afn, linha));

        lerTransicoes(afn);
        return afn;
    }

    private void lerEstadosFinais(Automato afn, String linha) {
        if (linha.isEmpty()) return;

        // valida todos antes de adicionar, para não salvar uma entrada pela metade
        List<Integer> finais = new ArrayList<>();
        for (String parte : linha.split("\\s+")) {
            int estado = Integer.parseInt(parte);
            if (!afn.getEstados().contains(estado)) {
                throw new IllegalArgumentException("Estado inexistente: " + estado);
            }
            finais.add(estado);
        }
        finais.forEach(afn::adicionarEstadoFinal);
    }

    private void lerTransicoes(Automato afn) {
        System.out.println("Transições no formato: origem símbolo destino (ex: 0 a 1)");
        System.out.println("Digite 'fim' para encerrar.");

        while (true) {
            System.out.print("> ");
            String linha = scanner.nextLine().trim();
            if (linha.equalsIgnoreCase("fim")) return;

            try {
                String[] partes = linha.split("\\s+");
                if (partes.length != 3 || partes[1].length() != 1) {
                    throw new IllegalArgumentException("Formato inválido");
                }
                afn.adicionarTransicao(
                        Integer.parseInt(partes[0]),
                        partes[1].charAt(0),
                        Integer.parseInt(partes[2]));
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    // repete a pergunta até a entrada ser válida
    private void perguntar(String mensagem, Consumer<String> acao) {
        while (true) {
            System.out.print(mensagem);
            try {
                acao.accept(scanner.nextLine().trim());
                return;
            } catch (IllegalArgumentException e) { // inclui NumberFormatException
                System.out.println("Entrada inválida: " + e.getMessage());
            }
        }
    }
}