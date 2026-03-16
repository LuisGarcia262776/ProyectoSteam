/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.steampersistencia;

import com.mycompany.steamdominio.Videojuego;
import com.mycompany.steamdtos.NuevoVideojuegoDTO;
import com.mycompany.steamdtos.VideojuegoActualizadoDTO;
import java.util.List;

/**
 *
 * @author LABORATORIOS
 */
public interface IVideojuegosDAO {
    
    public Videojuego crear(NuevoVideojuegoDTO nuevoVideojuego)throws PersistenciaException;
    
    public abstract List<Videojuego> consultar() throws PersistenciaException;
    
    public abstract Videojuego eliminar(long id) throws PersistenciaException;
    
    public abstract Videojuego actualizar(VideojuegoActualizadoDTO videojuegoActualizado) throws PersistenciaException;
    
    public abstract Videojuego consultar(Long id) throws PersistenciaException;
    
}
