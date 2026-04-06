package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class Operario here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Operario extends MecanicoOperario
{   
    protected int numeroMontajesRealizados;
    public static int MONTAJES_OPERARIO_EFICIENTE = 10;
    public static int MONTAJES_OPERARIO_ESTANDAR = 0;
    
    public Operario(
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
        this.numeroMontajesRealizados = this.MONTAJES_OPERARIO_ESTANDAR;
    }
    
    public void aumentarNumeroMontajesRealizados() 
    {
        this.numeroMontajesRealizados += 1;
    }
    
    public int getNumeroMontajesRealizados()
    {
        return this.numeroMontajesRealizados;
    }
    
    public String toString()
    {
        return String.format(
            "Trabajador: " +
            "\n  - tipo: %s" +
            "\n  - numero montajes realizados: %s" +
            "\n  - nombre: %s" +
            "\n  - apellidos: %s" +
            "\n  - dni: %s" +
            "\n  - direccion: %s" +
            "\n  - numero seguridad social: %s" +
            "\n  - salario: %.2f €" +
            "\n  - fecha ingreso: %s" +
            "\n\n",
            this.getClass().getSimpleName(),
            this.numeroMontajesRealizados,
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