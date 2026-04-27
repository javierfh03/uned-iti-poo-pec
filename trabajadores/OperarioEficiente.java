package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class OperarioEfeciente here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OperarioEficiente extends Operario
{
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
    
    public int getTiempoDedicacion() {
        return 1 * 1000;
    }
}