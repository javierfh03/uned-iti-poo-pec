package trabajadores;

import java.time.LocalDate;
import montaje.CadenaMontaje;
import vehiculos.Vehiculo;

/**
 * Write a description of class GestorPlanta here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GestorPlanta extends Trabajador
{
    public GestorPlanta(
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
    
    public void establecerVehiculoEnCadenaDEMontaje(
        CadenaMontaje cadenaMontaje, 
        Vehiculo vehiculo
    )
    {
        
    }
}