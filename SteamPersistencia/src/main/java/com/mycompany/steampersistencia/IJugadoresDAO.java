/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.steampersistencia;

import com.mycompany.steamdominio.Jugador;

/**
 *
 * @author LABORATORIOS
 */
public interface IJugadoresDAO {
    
    public abstract Jugador crear(NuevoJugadorDTO nuevoJugador)throws PersistenciaException;
    
}
