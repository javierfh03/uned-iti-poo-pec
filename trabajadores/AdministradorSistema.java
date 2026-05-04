package trabajadores;

import java.time.LocalDate;

/**
 * Clase que representa al administrador del sistema encargado de restaurar el software.
 */
public class AdministradorSistema extends Trabajador
{
    /**
     * Constructor de la clase con los datos necesarios para registrar al administrador.
     */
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
    
    /**
     * Metodo que simula el tiempo necesario para arreglar fallos en el sistema de gestion.
     */
    public void arreglarGestion()
    {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("Error durante la restauracion de la gestion.");
        }
    }
    
    /**
     * Metodo que simula el tiempo necesario para restaurar el funcionamiento de las cadenas de montaje.
     */
    public void arreglarMontaje()
    {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.err.println("Error durante la restauracion del montaje.");
        }   
    }
}