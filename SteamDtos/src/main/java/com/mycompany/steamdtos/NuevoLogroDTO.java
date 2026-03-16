/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.steamdtos;

/**
 *
 * @author LABORATORIOS
 */
public class NuevoLogroDTO {
    private String nombre;
    private Integer puntos;

    public NuevoLogroDTO(String nombre, Integer puntos) {
        this.nombre = nombre;
        this.puntos = puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getPuntos() {
        return puntos;
    }
    
    
}
