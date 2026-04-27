package gestion;

import vehiculos.Vehiculo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import vehiculos.Turismo;
import vehiculos.Furgoneta;
import vehiculos.Deportivo;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * Write a description of class AlmacenMemoria here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AlmacenMemoria implements Almacen
{
    private ArrayList<Turismo> inventarioTurismos;
    private ArrayList<Deportivo> inventarioDeportivos;
    private ArrayList<Furgoneta> inventarioFurgonetas;
    private ArrayList<Motor> inventarioMotores;
    private ArrayList<Tapiceria> inventarioTapicerias;
    private ArrayList<Rueda> inventarioRuedas;
    
    public AlmacenMemoria()
    {
        this.inventarioTurismos = new ArrayList<Turismo>();
        this.inventarioDeportivos = new ArrayList<Deportivo>();
        this.inventarioFurgonetas = new ArrayList<Furgoneta>();
        this.inventarioMotores = new ArrayList<Motor>();
        this.inventarioTapicerias = new ArrayList<Tapiceria>();
        this.inventarioRuedas = new ArrayList<Rueda>();
    }
    
    public void agregarVehiculo(Vehiculo vehiculo)
    {
        if (vehiculo instanceof Turismo) {
            this.inventarioTurismos.add((Turismo) vehiculo);
        } else if (vehiculo instanceof Deportivo) {
            this.inventarioDeportivos.add((Deportivo) vehiculo);
        } else if (vehiculo instanceof Furgoneta) {
            this.inventarioFurgonetas.add((Furgoneta) vehiculo);
        }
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

    public Motor extraerMotor(Motor motor)
    {
        if (this.inventarioMotores.remove(motor)) {
            return motor;
        }
        throw new NoSuchElementException("El motor especificado no existe");
    }
    
    public Tapiceria extraerTapiceria(Tapiceria tapiceria)
    {
        if (this.inventarioTapicerias.remove(tapiceria)) {
            return tapiceria;
        }
        throw new NoSuchElementException("La tapiceria especificada no existe");
    }
    
    public Rueda extraerRueda(Rueda rueda)
    {
        if (this.inventarioRuedas.remove(rueda)) {
            return rueda;
        }
        throw new NoSuchElementException("La rueda especificada no existe");
    }

    public Turismo extraerTurismo(Turismo turismo) {
        if (this.inventarioTurismos.remove(turismo)) {
            return turismo;
        }
        throw new NoSuchElementException("El turismo especificado no existe");
    }

    public Deportivo extraerDeportivo(Deportivo deportivo) {
        if (this.inventarioDeportivos.remove(deportivo)) {
            return deportivo;
        }
        throw new NoSuchElementException("El deportivo especificado no existe");
    }

    public Furgoneta extraerFurgoneta(Furgoneta furgoneta) {
        if (this.inventarioFurgonetas.remove(furgoneta)) {
            return furgoneta;
        }
        throw new NoSuchElementException("La furgoneta especificada no existe");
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

    public Turismo[] obtenerTurismos() {
        return this.inventarioTurismos.toArray(Turismo[]::new);
    }

    public Deportivo[] obtenerDeportivos() {
        return this.inventarioDeportivos.toArray(Deportivo[]::new);
    }

    public Furgoneta[] obtenerFurgonetas() {
        return this.inventarioFurgonetas.toArray(Furgoneta[]::new);
    }
    
    public Vehiculo[] obtenerVehiculos()
    {
        ArrayList<Vehiculo> todos = new ArrayList<>();
        todos.addAll(inventarioTurismos);
        todos.addAll(inventarioDeportivos);
        todos.addAll(inventarioFurgonetas);
        return todos.toArray(Vehiculo[]::new);
    }
}