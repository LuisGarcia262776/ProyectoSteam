/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.steamdtos;

/**
 *
 * @author LABORATORIOS
 */
public class VideojuegoActualizadoDTO {
    private Long id;
    private String nombre;
    private Integer rating;

    public VideojuegoActualizadoDTO(Long id, String nombre, Integer rating) {
        this.id = id;
        this.nombre = nombre;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    
    
    
    
}
