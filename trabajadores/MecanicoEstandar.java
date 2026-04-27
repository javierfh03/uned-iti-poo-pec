package trabajadores;

import java.util.Random;
import java.time.LocalDate;

/**
 * Write a description of class MecanicoEstandar here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MecanicoEstandar extends Mecanico
{
    public MecanicoEstandar(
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
    
    public int getTiempoDedicacion() {
        return (new Random().nextInt(4) + 2) * 1000;
    }
}