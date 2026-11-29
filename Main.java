import input.LeitorAutomato;
import output.ExibidorAutomato;
import service.ConversorAFNParaAfD;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            var afn = new LeitorAutomato(scanner).ler();
            var resultado = new ConversorAFNParaAfD().converter(afn);
            new ExibidorAutomato().exibir(resultado);
        }
    }
}