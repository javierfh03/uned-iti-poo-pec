package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class Trabajador here.
 *
 * @author (your name)
 * @version (a version number or a date)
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

    public String getNombre()
    {
        return nombre;
    }

    public String getApellidos()
    {
        return apellidos;
    }

    public String getDni()
    {
        return dni;
    }

    public String getDireccion()
    {
        return direccion;
    }

    public String getNumeroSeguridadSocial()
    {
        return numeroSeguridadSocial;
    }

    public double getSalario()
    {
        return salario;
    }

    public LocalDate getFechaIngreso()
    {
        return fechaIngreso;
    }
    
    public String toString()
    {
        return String.format(
            "Trabajador: " +
            "\n  - tipo: %s" +
            "\n  - nombre: %s" +
            "\n  - apellidos: %s" +
            "\n  - dni: %s" +
            "\n  - direccion: %s" +
            "\n  - numero seguridad social: %s" +
            "\n  - salario: %.2f €" +
            "\n  - fecha ingreso: %s" +
            "\n\n",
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