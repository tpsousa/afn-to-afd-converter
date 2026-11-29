package models;

import lombok.Getter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EstadoAFD {

    @Getter
    int id;

    Set<Integer> estadosOriginais = new HashSet<>();

    public EstadoAFD () {}

    public EstadoAFD (int id){

        this.id = id;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EstadoAFD estadoAFD = (EstadoAFD) o;
        return getId() == estadoAFD.getId() && Objects.equals(estadosOriginais, estadoAFD.estadosOriginais);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "EstadoAFD{" +
                "id=" + id +
                ", estadosOriginais=" + estadosOriginais +
                '}';
    }
}

