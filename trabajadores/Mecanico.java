package trabajadores;

import java.time.LocalDate;

/**
 * Clase abstracta que representa el perfil de un mecanico encargado de reparaciones en la fabrica.
 */
public abstract class Mecanico extends MecanicoOperario
{
    protected int numeroReparacionesRealizadas;
    public static int REPARACIONES_MECANICO_EFICIENTE = 20;
    public static int REPARACIONES_MECANICO_ESTANDAR = 0;
    
    /**
     * Constructor de la clase que inicializa el historial de reparaciones del mecanico.
     */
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
    
    /**
     * Metodo que establece el numero de reparaciones del mecanico.
     */
    public void setNumeroReparacionesRealizas(int numeroReparacionesRealizadas)
    {
        this.numeroReparacionesRealizadas = numeroReparacionesRealizadas;
    }
    
    /**
     * Metodo que retorna el total de reparaciones efectuadas por el mecanico.
     */
    public int getNumeroReparacionesRealizas()
    {
        return this.numeroReparacionesRealizadas;
    }
    
    /**
     * Metodo que genera una cadena de texto con los datos del mecanico y su numero de reparaciones.
     */
    @Override
    public String toString() 
    {
        return String.format(
            "%s - Reparaciones: %d",
            super.toString(),
            this.numeroReparacionesRealizadas
        );
    }
}