package gestion;

import java.util.List;
import java.util.NoSuchElementException;
import trabajadores.Trabajador;
import trabajadores.Operario;
import trabajadores.Mecanico;
import trabajadores.AdministradorSistema;
import trabajadores.GestorPlanta;

/**
 * Interfaz que define las operaciones para la gestion general de los trabajadores en la planta.
 */
public interface GestionTrabajadores
{
    /**
     * Metodo que registra un nuevo trabajador en el sistema.
     */
    public void agregar(Trabajador trabajador) throws IllegalStateException;
    
    /**
     * Metodo que extrae un operario especifico del sistema.
     */
    public Operario extraerOperario(Operario operario) throws NoSuchElementException;
    
    /**
     * Metodo que extrae un mecanico especifico del sistema.
     */
    public Mecanico extraerMecanico(Mecanico mecanico) throws NoSuchElementException;
    
    /**
     * Metodo que extrae un administrador de sistema disponible.
     */
    public AdministradorSistema extraerAdministradorSistema() throws NoSuchElementException;
    
    /**
     * Metodo que extrae un gestor de planta disponible.
     */
    public GestorPlanta extraerGestorPlanta() throws NoSuchElementException;
    
    /**
     * Metodo que obtiene la lista completa de todos los trabajadores registrados.
     */
    public Trabajador[] obtenerTodosLosTrabajadores();
    
    /**
     * Metodo que busca y retorna un trabajador utilizando su DNI.
     */
    public Trabajador buscarTrabajadorPorDni(String dni) throws NoSuchElementException;
    
    /**
     * Metodo que devuelve un arreglo con todos los operarios.
     */
    public Operario[] obtenerTodosLosOperarios();
    
    /**
     * Metodo que devuelve un arreglo con todos los mecanicos.
     */
    public Mecanico[] obtenerTodosLosMecanicos();
}