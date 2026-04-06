package gestion;

import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Write a description of class AlmacenMemoria here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AlmacenMemoria implements Almacen
{
    private LinkedList<Vehiculo> inventarioVehiculos;
    private LinkedList<Motor> inventarioMotores;
    private LinkedList<Tapiceria> inventarioTapicerias;
    private LinkedList<Rueda> inventarioRuedas;
    
    public AlmacenMemoria()
    {
        this.inventarioVehiculos = new LinkedList<Vehiculo>();
        this.inventarioMotores = new LinkedList<Motor>();
        this.inventarioTapicerias = new LinkedList<Tapiceria>();
        this.inventarioRuedas = new LinkedList<Rueda>();
    }
    
    public void agregarVehiculo(Vehiculo vehiculo)
    {
        this.inventarioVehiculos.add(vehiculo);
    }
    
    public void agregarMotor(Motor motor)
    {
        this.inventarioMotores.add(motor);
    }
    
    public void agregarTapiceria(Tapiceria tapiceria)
    {
        this.inventarioTapicerias.add(tapiceria);
    }
    
    public void agregarRueda(Rueda rueda)
    {
        this.inventarioRuedas.add(rueda);
    }
    
    public Motor extraerMotor()
    {
        if (this.inventarioMotores.isEmpty()) {
            throw new NoSuchElementException("No hay motores disponibles");
        }
        
        return this.inventarioMotores.poll();
    }
    
    public Tapiceria extraerTapiceria()
    {
        if (this.inventarioTapicerias.isEmpty()) {
            throw new NoSuchElementException("No hay tapicerias disponibles");
        }
        
        return this.inventarioTapicerias.poll();
    }
    
    public Rueda extraerRueda()
    {
        if (this.inventarioRuedas.isEmpty()) {
            throw new NoSuchElementException("No hay ruedas disponibles");
        }
        
        return this.inventarioRuedas.poll();
    }
    
    public Vehiculo extraerVehiculo()
    {
        if (this.inventarioVehiculos.isEmpty()) {
            throw new NoSuchElementException("No hay vehiculos disponibles");
        }
        
        return this.inventarioVehiculos.poll();
    }
    
    public Motor[] obtenerMotores()
    {
        return this.inventarioMotores.toArray(Motor[]::new);
    }
    
    public Tapiceria[] obtenerTapicerias()
    {
        return this.inventarioTapicerias.toArray(Tapiceria[]::new);
    }
    
    public Rueda[] obtenerRuedas()
    {
        return this.inventarioRuedas.toArray(Rueda[]::new);
    }
    
    public Vehiculo[] obtenerVehiculos()
    {
        return this.inventarioVehiculos.toArray(Vehiculo[]::new);
    }
}