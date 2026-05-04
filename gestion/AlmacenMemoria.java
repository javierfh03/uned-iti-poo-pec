package gestion;

import java.util.ArrayList;
import vehiculos.Vehiculo;
import vehiculos.Furgoneta;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;
import java.util.NoSuchElementException;

/**
 * Clase que implementa el almacen de vehiculos y componentes utilizando memoria RAM.
 */
public class AlmacenMemoria implements Almacen
{
    private ArrayList<Turismo> inventarioTurismos;
    private ArrayList<Deportivo> inventarioDeportivos;
    private ArrayList<Furgoneta> inventarioFurgonetas;
    private ArrayList<Motor> inventarioMotores;
    private ArrayList<Tapiceria> inventarioTapicerias;
    private ArrayList<Rueda> inventarioRuedas;
    
    /**
     * Constructor de la clase que inicializa las listas de inventario.
     */
    public AlmacenMemoria()
    {
        this.inventarioTurismos = new ArrayList<Turismo>();
        this.inventarioDeportivos = new ArrayList<Deportivo>();
        this.inventarioFurgonetas = new ArrayList<Furgoneta>();
        this.inventarioMotores = new ArrayList<Motor>();
        this.inventarioTapicerias = new ArrayList<Tapiceria>();
        this.inventarioRuedas = new ArrayList<Rueda>();
    }
    
    /**
     * Metodo que clasifica y guarda un vehiculo en su inventario correspondiente.
     */
    @Override
    public void agregarVehiculo(Vehiculo vehiculo)
    {
        if (vehiculo instanceof Turismo) 
        {
            this.inventarioTurismos.add((Turismo) vehiculo);
        } 
        else if (vehiculo instanceof Deportivo) 
        {
            this.inventarioDeportivos.add((Deportivo) vehiculo);
        } 
        else if (vehiculo instanceof Furgoneta) 
        {
            this.inventarioFurgonetas.add((Furgoneta) vehiculo);
        }
    }
    
    /**
     * Metodo que agrega un motor al inventario.
     */
    @Override
    public void agregarMotor(Motor motor)
    {
        this.inventarioMotores.add(motor);
    }
    
    /**
     * Metodo que agrega una tapiceria al inventario.
     */
    @Override
    public void agregarTapiceria(Tapiceria tapiceria)
    {
        this.inventarioTapicerias.add(tapiceria);
    }
    
    /**
     * Metodo que agrega una rueda al inventario.
     */
    @Override
    public void agregarRueda(Rueda rueda)
    {
        this.inventarioRuedas.add(rueda);
    }

    /**
     * Metodo que extrae un motor si se encuentra en el inventario.
     */
    @Override
    public Motor extraerMotor(Motor motor) throws NoSuchElementException
    {
        if (this.inventarioMotores.remove(motor)) 
        {
            return motor;
        }
        throw new NoSuchElementException("El motor especificado no existe");
    }
    
    /**
     * Metodo que extrae una tapiceria si se encuentra en el inventario.
     */
    @Override
    public Tapiceria extraerTapiceria(Tapiceria tapiceria) throws NoSuchElementException
    {
        if (this.inventarioTapicerias.remove(tapiceria)) 
        {
            return tapiceria;
        }
        throw new NoSuchElementException("La tapiceria especificada no existe");
    }
    
    /**
     * Metodo que extrae una rueda si se encuentra en el inventario.
     */
    @Override
    public Rueda extraerRueda(Rueda rueda) throws NoSuchElementException
    {
        if (this.inventarioRuedas.remove(rueda)) 
        {
            return rueda;
        }
        throw new NoSuchElementException("La rueda especificada no existe");
    }

    /**
     * Metodo que extrae un turismo si se encuentra en el inventario.
     */
    @Override
    public Turismo extraerTurismo(Turismo turismo) throws NoSuchElementException
    {
        if (this.inventarioTurismos.remove(turismo)) 
        {
            return turismo;
        }
        throw new NoSuchElementException("El turismo especificado no existe");
    }

    /**
     * Metodo que extrae un deportivo si se encuentra en el inventario.
     */
    @Override
    public Deportivo extraerDeportivo(Deportivo deportivo) throws NoSuchElementException
    {
        if (this.inventarioDeportivos.remove(deportivo)) 
        {
            return deportivo;
        }
        throw new NoSuchElementException("El deportivo especificado no existe");
    }

    /**
     * Metodo que extrae una furgoneta si se encuentra en el inventario.
     */
    @Override
    public Furgoneta extraerFurgoneta(Furgoneta furgoneta) throws NoSuchElementException
    {
        if (this.inventarioFurgonetas.remove(furgoneta)) 
        {
            return furgoneta;
        }
        throw new NoSuchElementException("La furgoneta especificada no existe");
    }
    
    /**
     * Metodo que devuelve un arreglo con todos los motores almacenados.
     */
    @Override
    public Motor[] obtenerMotores()
    {
        return this.inventarioMotores.toArray(Motor[]::new);
    }
    
    /**
     * Metodo que devuelve un arreglo con todas las tapicerias almacenadas.
     */
    @Override
    public Tapiceria[] obtenerTapicerias()
    {
        return this.inventarioTapicerias.toArray(Tapiceria[]::new);
    }
    
    /**
     * Metodo que devuelve un arreglo con todas las ruedas almacenadas.
     */
    @Override
    public Rueda[] obtenerRuedas()
    {
        return this.inventarioRuedas.toArray(Rueda[]::new);
    }

    /**
     * Metodo que devuelve un arreglo con todos los turismos almacenados.
     */
    public Turismo[] obtenerTurismos() 
    {
        return this.inventarioTurismos.toArray(Turismo[]::new);
    }

    /**
     * Metodo que devuelve un arreglo con todos los deportivos almacenados.
     */
    @Override
    public Deportivo[] obtenerDeportivos() 
    {
        return this.inventarioDeportivos.toArray(Deportivo[]::new);
    }

    /**
     * Metodo que devuelve un arreglo con todas las furgonetas almacenadas.
     */
    @Override
    public Furgoneta[] obtenerFurgonetas() 
    {
        return this.inventarioFurgonetas.toArray(Furgoneta[]::new);
    }
    
    /**
     * Metodo que agrupa y devuelve todos los vehiculos almacenados.
     */
    @Override
    public Vehiculo[] obtenerVehiculos()
    {
        ArrayList<Vehiculo> todos = new ArrayList<>();
        todos.addAll(inventarioTurismos);
        todos.addAll(inventarioDeportivos);
        todos.addAll(inventarioFurgonetas);
        return todos.toArray(Vehiculo[]::new);
    }
}
