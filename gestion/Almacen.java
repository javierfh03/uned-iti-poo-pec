package gestion;

import vehiculos.Vehiculo;
import vehiculos.Furgoneta;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import java.util.NoSuchElementException;

/**
 * Interfaz que define las operaciones para almacenar y extraer piezas y vehiculos.
 */
public interface Almacen
{
    /**
     * Metodo que agrega un vehiculo generico al almacen.
     */
    public void agregarVehiculo(Vehiculo vehiculo);
    
    /**
     * Metodo que agrega un motor al almacen.
     */
    public void agregarMotor(Motor motor);
    
    /**
     * Metodo que agrega una tapiceria al almacen.
     */
    public void agregarTapiceria(Tapiceria tapiceria);
    
    /**
     * Metodo que agrega una rueda al almacen.
     */
    public void agregarRueda(Rueda rueda);
    
    /**
     * Metodo que extrae un motor especifico del almacen.
     */
    public Motor extraerMotor(Motor motor) throws NoSuchElementException;
    
    /**
     * Metodo que extrae una tapiceria especifica del almacen.
     */
    public Tapiceria extraerTapiceria(Tapiceria tapiceria) throws NoSuchElementException;
    
    /**
     * Metodo que extrae una rueda especifica del almacen.
     */
    public Rueda extraerRueda(Rueda rueda) throws NoSuchElementException;
    
    /**
     * Metodo que extrae una furgoneta especifica del almacen.
     */
    public Furgoneta extraerFurgoneta(Furgoneta furgoneta) throws NoSuchElementException;
    
    /**
     * Metodo que extrae un turismo especifico del almacen.
     */
    public Turismo extraerTurismo(Turismo turismo) throws NoSuchElementException;
    
    /**
     * Metodo que extrae un deportivo especifico del almacen.
     */
    public Deportivo extraerDeportivo(Deportivo deportivo) throws NoSuchElementException;
    
    /**
     * Metodo que obtiene todos los motores disponibles.
     */
    public Motor[] obtenerMotores();
    
    /**
     * Metodo que obtiene todas las tapicerias disponibles.
     */
    public Tapiceria[] obtenerTapicerias();
    
    /**
     * Metodo que obtiene todas las ruedas disponibles.
     */
    public Rueda[] obtenerRuedas();
    
    /**
     * Metodo que obtiene todos los vehiculos disponibles.
     */
    public Vehiculo[] obtenerVehiculos();
    
    /**
     * Metodo que obtiene todas las furgonetas disponibles.
     */
    public Furgoneta[] obtenerFurgonetas();
    
    /**
     * Metodo que obtiene todos los turismos disponibles.
     */
    public Turismo[] obtenerTurismos();
    
    /**
     * Metodo que obtiene todos los deportivos disponibles.
     */
    public Deportivo[] obtenerDeportivos();
}