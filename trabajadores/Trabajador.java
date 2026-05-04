package trabajadores;

import java.time.LocalDate;

/**
 * Esta clase abstracta representa a un trabajador, todos los tipos de trabajadores
 * heredan de esta clase.
 */
public abstract class Trabajador
{
    protected String nombre;
    protected String apellidos;
    protected String dni;
    protected String direccion;
    protected String numeroSeguridadSocial;
    protected double salario;
    protected LocalDate fechaIngreso;
    
    /**
     * Constructor de la clase con los datos que nos interesa almacenar del trabajador.
     */
    public Trabajador(
        String nombre,
        String apellidos,
        String dni, 
        String direccion,
        String numeroSeguridadSocial, 
        double salario, 
        LocalDate fechaIngreso
    ) 
    {

        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
        this.direccion = direccion;
        this.numeroSeguridadSocial = numeroSeguridadSocial;
        this.salario = salario;
        this.fechaIngreso = fechaIngreso;
    }

    /**
     * Metodo que retorna el nombre del trabajador.
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     * Metodo que retorna los apellidos del trabajador.
     */
    public String getApellidos()
    {
        return apellidos;
    }

    /**
     * Metodo que retorna el DNI del trabajador.
     */
    public String getDni()
    {
        return dni;
    }

    /**
     * Metodo que retorna la direccion del trabajador.
     */
    public String getDireccion()
    {
        return direccion;
    }

    /**
     * Metodo que retorna el numero de la SS del trabajador.
     */
    public String getNumeroSeguridadSocial()
    {
        return numeroSeguridadSocial;
    }

    /**
     * Metodo que retorna el numero de la SS del trabajador.
     */
    public double getSalario()
    {
        return salario;
    }

    /**
     * Metodo que retorna el la fecha en la que empezo a trabajar
     * un trabajador.
     */
    public LocalDate getFechaIngreso()
    {
        return fechaIngreso;
    }
    
    /**
     * Metodo que transforma todos los datos del trabajador en String.
     */
    @Override
    public String toString()
    {
        return String.format(
            "%s: %s %s - DNI: %s - Dir: %s - NSS: %s - Salario: %.2f € - Ingreso: %s",
            this.getClass().getSimpleName(),
            this.nombre,
            this.apellidos,
            this.dni,
            this.direccion,
            this.numeroSeguridadSocial,
            this.salario,
            this.fechaIngreso
        );
    }
}