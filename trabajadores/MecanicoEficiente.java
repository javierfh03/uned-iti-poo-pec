package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class MecanicoEfeciente here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MecanicoEficiente extends Mecanico
{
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
    
    public int getTiempoDedicacion() {
        return 1 * 1000;
    }
}