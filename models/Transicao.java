package models;

/*Atributo	Tipo
origem	int
simbolo	char
destino	int

Métodos:
- Construtor.
- Getters.
- toString().
Essa classe é opcional na implementação.

Por quê? Porque a estrutura Map<Integer, Map<Character, Set<Integer>>> já consegue armazenar todas as transições.
*/

//forma representativa da transicao,ja que a logica da aplicacao nao utiliza essa classe
import lombok.Getter;
import lombok.Setter;

public class Transicao {


    @Getter
    @Setter
    int origem;

    @Getter
    @Setter
    char simbolo;

    @Getter
    @Setter
    int destino;

    public Transicao (){

    }

    public Transicao (int origem,char simbolo, int destino ) {

        this.origem = origem;
        this.simbolo = simbolo;
        this.destino = destino;

    }

    @Override
    public String toString() {
        return "Transicao{" +
                "origem=" + origem +
                ", simbolo=" + simbolo +
                ", destino=" + destino +
                '}';
    }
}
