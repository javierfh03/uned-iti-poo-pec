package trabajadores;

import java.time.LocalDate;
import montaje.CadenaMontaje;
import gestion.GestionTrabajadores;
import vehiculos.Vehiculo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.NoSuchElementException;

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
    
    public void establecerVehiculoEnCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        Vehiculo vehiculo
    )
    {
        cadenaMontaje.setVehiculoEnConstruccion(vehiculo);
    }
    
    public Vehiculo extraerVehiculoDeMontaje(CadenaMontaje cadenaMontaje)
    {
        Vehiculo vehiculo = cadenaMontaje.getVehiculo();
        
        cadenaMontaje.reiniciarCadena();
        
        return vehiculo;
    }

    public Mecanico llamarMecanicoAleatorio(GestionTrabajadores gestionTrabajadores)
    {
        Mecanico[] mecanicosDisponibles = gestionTrabajadores.obtenerTodosLosMecanicos();
        Random random = new Random();
        int indiceAleatorio = random.nextInt(mecanicosDisponibles.length);
    
        if (mecanicosDisponibles.length == 0) 
        {
            throw new NoSuchElementException("No hay mecanicos disponibles en el sistema");
        }
        
        Mecanico elegido = mecanicosDisponibles[indiceAleatorio];
    
        return gestionTrabajadores.extraerMecanico(elegido);
    }
    
    public void reinsertarMecanico(GestionTrabajadores gestionTrabajadores, Mecanico mecanico)
    {
        gestionTrabajadores.agregar(mecanico);
    }
    
    public void asignarOperadoresConCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        GestionTrabajadores gestionTrabajadores
        )
    {
        if (gestionTrabajadores.obtenerTodosLosOperarios().length < 4) 
        {
            throw new IllegalStateException("No hay suficientes operarios (mínimo 4) para la cadena de montaje.");
        }
    
        cadenaMontaje.asignarOperadoresConRobots(
            new Operario [] {
                this.extraerOperarioAleatorio(gestionTrabajadores),
                this.extraerOperarioAleatorio(gestionTrabajadores),
                this.extraerOperarioAleatorio(gestionTrabajadores),
                this.extraerOperarioAleatorio(gestionTrabajadores)
            }
        );
    }

    private Operario extraerOperarioAleatorio(GestionTrabajadores gestion) 
    {
        Operario[] disponibles = gestion.obtenerTodosLosOperarios();
        Random random = new Random();
        Operario elegido = disponibles[random.nextInt(disponibles.length)];
        
        return gestion.extraerOperario(elegido);
    }
    
    public void extraerOperadoresDeCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        GestionTrabajadores gestionTrabajadores
    ) 
    {
        ArrayList<Operario> operarios = new ArrayList<>();
        operarios.addAll(Arrays.asList(cadenaMontaje.extraerOperarios()));
                
        for (Operario operario : operarios)
        {
            gestionTrabajadores.agregar(operario);
        }
    }
}