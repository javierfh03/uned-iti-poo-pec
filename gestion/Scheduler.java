package gestion;

import montaje.CadenaMontaje;
import vehiculos.Deportivo;
import vehiculos.Turismo;
import vehiculos.Furgoneta;
import vehiculos.Vehiculo;
import trabajadores.Operario;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import javax.naming.ServiceUnavailableException;

/**
 * Clase abstracta que define el comportamiento base para programar tareas en las cadenas.
 */
public abstract class Scheduler
{
    protected GestionTrabajadores gestionTrabajadores;
    protected Almacen almacen;
    protected boolean trabajadoresListos;
    protected DashBoard dashBoard;
    
    /**
     * Constructor de la clase que inicializa las dependencias necesarias para orquestar la planta.
     */
    public Scheduler(
        GestionTrabajadores gestionTrabajadores, 
        Almacen almacen,
        DashBoard dashBoard
    )
    {
        this.gestionTrabajadores = gestionTrabajadores;
        this.almacen = almacen;
        this.dashBoard = dashBoard;
        this.trabajadoresListos = false;
    }
    
    /**
     * Metodo abstracto que delega la logica especifica de ejecucion del montaje a las subclases.
     */
    protected abstract void ejecutarMontaje(CadenaMontaje cadenaMontaje) throws IllegalStateException, ServiceUnavailableException;
    
    /**
     * Metodo que solicita el inicio del montaje en la cadena de turismos.
     */
    public void ejecutarMontajeTurismo() throws IllegalStateException, ServiceUnavailableException
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeTutismos());
    }
    
    /**
     * Metodo que solicita el inicio del montaje en la cadena de deportivos.
     */
    public void ejecutarMontajeDeportivo() throws IllegalStateException, ServiceUnavailableException
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeDeportivos());
    }
    
    /**
     * Metodo que solicita el inicio del montaje en la cadena de furgonetas.
     */
    public void ejecutarMontajeFurgonetas() throws IllegalStateException, ServiceUnavailableException
    {
        this.ejecutarMontaje(this.dashBoard.getCadenaMontajeFurgonetas());
    }
    
    /**
     * Metodo que introduce un fallo aleatorio en la cinta transportadora con una probabilidad del 30%.
     */
    protected void simularErrorEnCadena() throws IllegalStateException
    {
        Random random = new Random();
        
        if (random.nextInt(100) < 30) 
        {
            throw new IllegalStateException("La cinta se acaba de estropear");
        }
    }
}