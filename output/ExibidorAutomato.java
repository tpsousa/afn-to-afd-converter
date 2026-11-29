package output;

import models.EstadoAFD;
import service.ConversorAFNParaAfD.Resultado;

import java.util.TreeSet;

public class ExibidorAutomato {

    public void exibir(Resultado resultado) {
        var afd = resultado.afd();
        var alfabeto = new TreeSet<>(afd.getAlfabeto());

        System.out.println("\n=== AFD RESULTANTE ===");
        System.out.println("-> inicial | * final\n");

        System.out.printf("%-6s%-8s%-20s", "", "Estado", "Conjunto do AFN");
        for (char simbolo : alfabeto) {
            System.out.printf("%-8s", simbolo);
        }
        System.out.println();

        for (EstadoAFD estado : resultado.estados()) {
            int id = estado.getId();

            String marca = "";
            if (afd.getEstadoInicial() == id) marca += "->";
            if (afd.getEstadosFinais().contains(id)) marca += "*";

            System.out.printf("%-6s%-8s%-20s",
                    marca, "q" + id, new TreeSet<>(estado.getEstadosOriginais()));

            for (char simbolo : alfabeto) {
                // no AFD há exatamente um destino por símbolo
                int destino = afd.obterDestino(id, simbolo).iterator().next();
                System.out.printf("%-8s", "q" + destino);
            }
            System.out.println();
        }
    }
}