package trabajadores;

import java.util.Random;
import java.time.LocalDate;

/**
 * Clase que representa a un mecanico con experiencia estandar y tiempos de reparacion variables.
 */
public class MecanicoEstandar extends Mecanico
{
    /**
     * Constructor de la clase que inicializa a un mecanico sin experiencia previa acumulada.
     */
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
    
    /**
     * Metodo que retorna un tiempo de dedicacion aleatorio entre 2 y 5 segundos.
     */
    @Override
    public int getTiempoDedicacion() {
        return (new Random().nextInt(4) + 2) * 1000;
    }
    
    /**
     * Metodo que crea una instancia de MecanicoExperto a partir de los datos 
     * del mecanico estandar actual para simular un ascenso por experiencia.
     */
    public MecanicoEficiente ascenderMecanicoExperto() 
    {
        return new MecanicoEficiente(
            this.getNombre(),
            this.getApellidos(),
            this.getDni(),
            this.getDireccion(),
            this.getNumeroSeguridadSocial(),
            this.getSalario(),
            this.getFechaIngreso()
        );
    }
}