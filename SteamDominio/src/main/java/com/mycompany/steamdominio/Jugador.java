/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.steamdominio;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author LABORATORIOS
 */
@Entity
@Table(name = "jugadores")
public class Jugador implements Serializable {

    @Id
    @Column(name = "id_jugador")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Jugador() {
    }

    public Jugador(String pseudonimo, Sexo sexo, LocalDate fechaNacimiento) {
        this.pseudonimo = pseudonimo;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Jugador(String pseudonimo, Sexo sexo, LocalDate fechaNacimiento, List<Videojuego> videojuego) {
        this.pseudonimo = pseudonimo;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.videojuego = videojuego;
    }
    
    @Column(name = "pseudonimo", length = 30, nullable = false, unique = true)
    private String pseudonimo;
    
    @Column(name = "sexo", nullable = false)
    @Enumerated(EnumType.STRING)
    private Sexo sexo;
    
    @Column(name = "fecha_nacimiento", nullable = false)
    @Temporal(TemporalType.DATE)
    private LocalDate fechaNacimiento;
    
    @ManyToMany()
    //Esta tabla es por la relacion que pasa cuando es muchos a muchos que se crear una tabla por eso no es JoinColumn
    //Corchete se pone solo cuando son varias pero casi mumca se ocupan lso corchetes
    @JoinTable(name = "jugadores_videojuegos", 
            joinColumns = @JoinColumn(name = "id_jugador"), 
            inverseJoinColumns = @JoinColumn(name = "id_videojuego")
    )
    private List <Videojuego> videojuego;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPseudonimo() {
        return pseudonimo;
    }

    public void setPseudonimo(String pseudonimo) {
        this.pseudonimo = pseudonimo;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public List<Videojuego> getVideojuego() {
        return videojuego;
    }

    public void setVideojuego(List<Videojuego> videojuego) {
        this.videojuego = videojuego;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Jugador)) {
            return false;
        }
        Jugador other = (Jugador) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.steamdominio.Jugador[ id=" + id + " ]";
    }
    
}
