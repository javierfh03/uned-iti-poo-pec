package trabajadores;

import java.time.LocalDate;

/**
 * Clase abstracta que representa a trabajadores de tipo mecanico y operario.
 * Contiene el metodo de tiempo de dedicacion para que todas las clases hijas
 * reescriban el metodo.
 */
public abstract class MecanicoOperario extends Trabajador
{
    /**
     * Constructor de la clase con los datos que nos interesa almacenar del trabajador.
     */
    public MecanicoOperario(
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
    }
    
    /**
     * Metodo que obtiene el tiempo de dedicacion de trabajadores que contengan
     * un tiempo de dedicaccion para terminar una tarea.
     */
    public abstract int getTiempoDedicacion();
}