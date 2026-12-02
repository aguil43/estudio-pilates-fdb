/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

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
}
