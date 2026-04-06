package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class MecanicoOperario here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class MecanicoOperario extends Trabajador
{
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
    
    public abstract int getTiempoDedicacion();
}