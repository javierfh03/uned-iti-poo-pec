package trabajadores;

import java.time.LocalDate;

/**
 * Clase que representa a un trabajador de tipo operario eficiente.
 */
public class OperarioEficiente extends Operario
{
    /**
     * Constructor de la clase con los datos que nos interesa almacenar del operario eficiente.
     */
    public OperarioEficiente(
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
        this.numeroMontajesRealizados = this.MONTAJES_OPERARIO_EFICIENTE;
    }
    
    /**
     * Metodo que regresa el tiempo de dedicacion del operario eficiente (1 segundo).
     */
    @Override
    public int getTiempoDedicacion() {
        return 1 * 1000;
    }
}