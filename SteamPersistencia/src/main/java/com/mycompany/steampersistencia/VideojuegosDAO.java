/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.steampersistencia;

import com.mycompany.steamdominio.Logro;
import com.mycompany.steamdominio.Videojuego;
import com.mycompany.steamdtos.NuevoLogroDTO;
import com.mycompany.steamdtos.NuevoVideojuegoDTO;
import com.mycompany.steamdtos.VideojuegoActualizadoDTO;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.PersistenceException;

/**
 *
 * @author LABORATORIOS
 */
public class VideojuegosDAO implements IVideojuegosDAO {

    private static final Logger LOGGER = Logger.getLogger(VideojuegosDAO.class.getName());
    
    @Override
    public Videojuego crear(NuevoVideojuegoDTO nuevoVideojuego) throws PersistenciaException {
            Videojuego videojuego = new Videojuego(nuevoVideojuego.getNombre(), nuevoVideojuego.getRating());
            List<Logro> nuevosLogros = new LinkedList<>();
            //Concertimos NuevoLogroDTO  a Logro
            for(NuevoLogroDTO nuevoLogro: nuevoVideojuego.getLogros()){
                //Relaciona rel lofro con el videojego nuevo
                Logro logro = new Logro(nuevoLogro.getNombre(), nuevoLogro.getPuntos());
                logro.setVideojuego(videojuego);
                nuevosLogros.add(logro);     
            }
            videojuego.setLogros(nuevosLogros);
            try{
                //Objeto que permite hacer operaciones de bd
                EntityManager entityManager = ManejadorConexiones.crearEntityManager();
                //Iniciar una transaccion
                entityManager.getTransaction().begin();
                //Operaciones de modificaicon de datos(create, delete, update)
                entityManager.persist(videojuego);
                //Formalizar las Operaciones
                entityManager.getTransaction().commit();
                return videojuego;
                
            }catch(PersistenceException ex){
                LOGGER.severe(ex.getMessage());
                throw new PersistenciaException("No se Pudo Crear el Videjouego", ex);
            }  
        }   

    @Override
    public List<Videojuego> consultar() throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Videojuego eliminar(long id) throws PersistenciaException {
        try{
            EntityManager entityManager = ManejadorConexiones.crearEntityManager();
            entityManager.getTransaction().begin();
            //Consultamos el videojuego por id
            Videojuego videojuego = entityManager.find(Videojuego.class, id);
            //Solicitamos la eliminacion
            entityManager.remove(videojuego);
            return videojuego;
        }catch(PersistenceException ex){
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No se Pudo Eliminar el Juego", ex);
        }
    }

    @Override
    public Videojuego actualizar(VideojuegoActualizadoDTO videojuegoActualizado) throws PersistenciaException {
        try{
            EntityManager entityManager = ManejadorConexiones.crearEntityManager();
            entityManager.getTransaction().begin();
            //Consultamos el videojuego por id
            Videojuego videojuegoGuardado = entityManager.find(Videojuego.class, videojuegoActualizado.getId());
            videojuegoGuardado.setNombre(videojuegoActualizado.getNombre());
            videojuegoGuardado.setRating(videojuegoActualizado.getRating());
            entityManager.persist(videojuegoGuardado);
            entityManager.getTransaction().commit();
            return videojuegoGuardado;
        }catch(PersistenceException ex){
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No se Pudo Actualizar el Juego", ex);
        }
    }

    @Override
    public Videojuego consultar(Long id) throws PersistenciaException {
        try{
            EntityManager entityManager = ManejadorConexiones.crearEntityManager();
            entityManager.getTransaction().begin();
            Videojuego videojuego = entityManager.find(Videojuego.class, id);
            entityManager.getTransaction().commit();
            return videojuego;
        }catch(PersistenceException ex){
            LOGGER.severe(ex.getMessage());
            throw new PersistenciaException("No se Pudo Consultar el Videojuego" + id, ex);
         } 
        
    }
  
    
}
