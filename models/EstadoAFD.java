package models;

import java.util.Set;

public class EstadoAFD {

    private final int id;
    private final Set<Integer> estadosOriginais;

    public EstadoAFD(int id, Set<Integer> estadosOriginais) {
        this.id = id;
        this.estadosOriginais = Set.copyOf(estadosOriginais); // cópia imutável
    }

    public int getId() {
        return id;
    }

    public Set<Integer> getEstadosOriginais() {
        return estadosOriginais;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EstadoAFD outro)) return false;
        return estadosOriginais.equals(outro.estadosOriginais);
    }

    @Override
    public int hashCode() {
        return estadosOriginais.hashCode();
    }

    @Override
    public String toString() {
        return "q" + id + " = " + estadosOriginais;
    }
}