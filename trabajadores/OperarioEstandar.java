package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class OperarioEstandar here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OperarioEstandar extends Operario
{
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
    
    public int getTiempoDedicacion() {
        return 3 * 1000;
    }
}