package trabajadores;

import java.time.LocalDate;

/**
 * Write a description of class AdministradorSistema here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AdministradorSistema extends Trabajador
{
    public AdministradorSistema(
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
    
    public void arreglarGestion()
    {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("Error durante la restauracion de la gestion.");
        }
    }
    
    public void arreglarMontaje()
    {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.err.println("Error durante la restauracion del montaje.");
        }   
    }
}