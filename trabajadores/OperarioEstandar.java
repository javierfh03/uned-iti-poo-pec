package trabajadores;

import java.time.LocalDate;

/**
 * Clase que representa a un trabajador de tipo operario estandar.
 */
public class OperarioEstandar extends Operario
{
    /**
     * Constructor de la clase con los datos que nos interesa almacenar del operario estandar.
     */
    public OperarioEstandar(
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
     * Metodo que regresa el tiempo de dedicacion del operario estandar (3 segundos).
     */
    @Override
    public int getTiempoDedicacion() 
    {
        return 3 * 1000;
    }
    
    /**
     * Metodo que crea una instancia de OperarioEficiente a partir de los datos 
     * del operario estandar actual para simular un ascenso.
     */
    public OperarioEficiente ascenderOperarioEficiente() 
    {
        return new OperarioEficiente(
            this.getNombre(),
            this.getApellidos(),
            this.getDni(),
            this.getDireccion(),
            this.getNumeroSeguridadSocial(),
            this.getSalario(),
            this.getFechaIngreso()
        );
    }
}