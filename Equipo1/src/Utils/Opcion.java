/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import java.util.Objects;

/**
 *
 * @author aguil
 */
public class Opcion {
    private final Integer valor;
    private final String texto;

    public Opcion(Integer valor, String texto) {
        this.valor = valor;
        this.texto = texto;
    }
    
    public Integer getValor() { 
        return valor; 
    }

    @Override
    public String toString() { 
        return valor + "-. " + texto; 
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Opcion)) return false;
        Opcion otra = (Opcion) o;
        return java.util.Objects.equals(valor, otra.valor);
    }
}
