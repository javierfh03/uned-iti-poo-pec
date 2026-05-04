package trabajadores;

import java.time.LocalDate;

/**
 * Clase que representa a un mecanico con alta experiencia y rapidez en las reparaciones.
 */
public class MecanicoEficiente extends Mecanico
{
    /**
     * Constructor de la clase que establece el umbral de reparaciones para ser considerado eficiente.
     */
    public MecanicoEficiente(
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
        this.numeroReparacionesRealizadas = this.REPARACIONES_MECANICO_EFICIENTE;
    }
    
    /**
     * Metodo que retorna el tiempo de dedicacion fijo de un mecanico eficiente (1 segundo).
     */
    @Override
    public int getTiempoDedicacion() {
        return 1 * 1000;
    }
}