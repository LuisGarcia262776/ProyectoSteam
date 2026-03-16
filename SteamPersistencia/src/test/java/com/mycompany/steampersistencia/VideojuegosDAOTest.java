/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.steampersistencia;

import com.mycompany.steamdominio.Videojuego;
import com.mycompany.steamdtos.NuevoLogroDTO;
import com.mycompany.steamdtos.NuevoVideojuegoDTO;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.function.Executable;

/**
 *
 * @author LABORATORIOS
 */
public class VideojuegosDAOTest {
    private VideojuegosDAO dao;
    
    public VideojuegosDAOTest() {
    }
    
    @BeforeEach()
    public void init(){
        this.dao = new VideojuegosDAO();
    }

    @Test
    public void testCrearVideojuegoFuncionaOk(){
        NuevoVideojuegoDTO nuevoVideojuego = new NuevoVideojuegoDTO("Counter Blox", 4);
        //Ejecucion
        assertDoesNotThrow(() ->{
           Videojuego videojuegoGuardado = dao.crear(nuevoVideojuego);
           assertNotNull(videojuegoGuardado.getId());
        });
       
        //teardown
    }
    
    @Test
    public void testBuscarVideojuegoFuncionaOk(){
        //set up
        Long idVideojuegoBuscado = 14L;
        //Ejecucion + Verficacion
        assertDoesNotThrow(() ->{
            Videojuego videojuegoBuscar = dao.consultar(idVideojuegoBuscado);
            //evita Falsos Positivos 
            assertNotNull(videojuegoBuscar);
            assertEquals(idVideojuegoBuscado, videojuegoBuscar.getId());
            assertNotNull(videojuegoBuscar.getNombre());
            assertNotNull(videojuegoBuscar.getRating());
            
        });
        
    }
    
    @Test
    public void testCrearVideojuegoConLogrosFuncionaOk(){
        NuevoLogroDTO nuevoLogro1 = new NuevoLogroDTO("100 Kills", 100);
        NuevoLogroDTO nuevoLogro2 = new NuevoLogroDTO("Pentakill", 900);
        NuevoVideojuegoDTO nuevoVideojuego = new NuevoVideojuegoDTO("Valorant", 5, Arrays.asList(nuevoLogro1, nuevoLogro2));
        //Ejecucion
        assertDoesNotThrow(() ->{
           Videojuego videojuegoGuardado = dao.crear(nuevoVideojuego);
           //verifica que el id se haya generado
           assertNotNull(videojuegoGuardado.getId());
           //
           assertEquals(nuevoVideojuego.getNombre(), videojuegoGuardado.getNombre());
           assertEquals(nuevoVideojuego.getRating(), videojuegoGuardado.getRating());
           assertEquals(nuevoVideojuego.getLogros().size(), videojuegoGuardado.getLogros().size());
        });

    }
    
}
