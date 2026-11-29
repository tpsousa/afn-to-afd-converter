package models;

/* Atributo	Tipo	Responsabilidade
estados	Set<Integer>	Estados do autômato
alfabeto	Set<Character>	Símbolos permitidos
estadoInicial	int	Estado inicial
estadosFinais	Set<Integer>	Estados finais
transicoes	Map<Integer, Map<Character, Set<Integer>>>	Função de transição

*/

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Automato {

    Set<Integer> estados = new HashSet<>();

    Set <Character> alfabeto = new HashSet<>();

    int estadoInicial;

    int estadosFinais;

    Map<Integer,Map<Character, Set <Integer>>> transicoes = new HashMap<>();

    public void adicionarTransicao(int estado) {


    }

    public void adicionarSimbolo(char character){


    }

    public void definirEstadoInicial(int estadp){


    }

    public void adicionarEstadoFinal (int estado){


    }

    public void AdicionarTransicao (int origem, char simbolo , int destino){


    }


    //no caso aqui provavelmente teria que criar uma interface
    public void obterDestino (int estado , char simbolo){


    }


}
