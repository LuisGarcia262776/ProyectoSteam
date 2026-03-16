package com.mycompany.steamdtos;

import java.util.LinkedList;
import java.util.List;

public class NuevoVideojuegoDTO {
    private String nombre;
    private Integer rating;
    private List<NuevoLogroDTO> logros;

    public NuevoVideojuegoDTO(String nombre, Integer rating) {
        this.nombre = nombre;
        this.rating = rating;
        this.logros = new LinkedList<>();
    }

    public NuevoVideojuegoDTO(String nombre, Integer rating, List<NuevoLogroDTO> logros) {
        this.nombre = nombre;
        this.rating = rating;
        this.logros = logros;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getRating() {
        return rating;
    }

    public List<NuevoLogroDTO> getLogros() {
        return logros;
    }
    
    
    
    
}
