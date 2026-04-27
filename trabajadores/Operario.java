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
            "%s - Montajes: %d",
            super.toString(),
            this.numeroMontajesRealizados
        );
    }
}