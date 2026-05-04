package trabajadores;

import java.time.LocalDate;

/**
 * Clase abstracta que representa a un trabajador de tipo operario.
 */
public abstract class Operario extends MecanicoOperario
{   
    protected int numeroMontajesRealizados;
    public static int MONTAJES_OPERARIO_EFICIENTE = 10;
    public static int MONTAJES_OPERARIO_ESTANDAR = 0;
    
    /**
     * Constructor de la clase con los datos que nos interesa almacenar del operario.
     */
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
    
    /**
     * Metodo que permite establecer o actualizar el numero de montajes realizados.
     */
    public void setNumeroMontajesRealizados(int numeroMontajesRealizados) 
    {
        this.numeroMontajesRealizados = numeroMontajesRealizados;
    }
    
    /**
     * Metodo que obtiene el numero de montajes realizados por el operario.
     */
    public int getNumeroMontajesRealizados()
    {
        return this.numeroMontajesRealizados;
    }
    
    /**
     * Metodo que transforma todos los datos del trabajador en String.
     * Se sobrescribe para mostrar los montajes realizados por el trabajador.
     */
    @Override
    public String toString() 
    {
        return String.format(
            "%s - Montajes: %d",
            super.toString(),
            this.numeroMontajesRealizados
        );
    }
}