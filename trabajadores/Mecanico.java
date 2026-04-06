package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class Mecanico here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Mecanico extends MecanicoOperario
{
    protected int numeroReparacionesRealizadas;
    public static int REPARACIONES_MECANICO_EFICIENTE = 20;
    public static int REPARACIONES_MECANICO_ESTANDAR = 0;
    
    public Mecanico(
        String nombre,
        String apellidos,
        String dni, 
        String direccion, 
        String numeroSeguridadSocial, 
        double salario, 
        LocalDate fechaIngreso
    ) 
    {
        super(
            nombre, 
            apellidos, 
            dni,
            direccion,
            numeroSeguridadSocial, 
            salario, 
            fechaIngreso
        );
        this.numeroReparacionesRealizadas = this.REPARACIONES_MECANICO_ESTANDAR;
    }
    
    public int getNumeroReparacionesRealizas()
    {
        return this.numeroReparacionesRealizadas;
    }
    
    public String toString()
    {
        return String.format(
            "Trabajador: " +
            "\n  - tipo: %s" +
            "\n  - numero reparaciones realizadas: %s" +
            "\n  - nombre: %s" +
            "\n  - apellidos: %s" +
            "\n  - dni: %s" +
            "\n  - direccion: %s" +
            "\n  - numero seguridad social: %s" +
            "\n  - salario: %.2f €" +
            "\n  - fecha ingreso: %s" +
            "\n\n",
            this.getClass().getSimpleName(),
            this.numeroReparacionesRealizadas,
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