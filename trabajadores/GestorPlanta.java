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
 * Clase que representa al gestor de planta encargado de monitorizar y configurar la produccion.
 */
public class GestorPlanta extends Trabajador
{
    /**
     * Constructor de la clase con los datos personales y profesionales del gestor de planta.
     */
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
    
    /**
     * Metodo que asigna un vehiculo especifico a una cadena de montaje para iniciar su produccion.
     */
    public void establecerVehiculoEnCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        Vehiculo vehiculo
    )
    {
        cadenaMontaje.setVehiculoEnConstruccion(vehiculo);
    }
    
    /**
     * Metodo que retira el vehiculo terminado de la cadena de montaje y la reinicia.
     */
    public Vehiculo extraerVehiculoDeMontaje(CadenaMontaje cadenaMontaje)
    {
        Vehiculo vehiculo = cadenaMontaje.getVehiculo();
        cadenaMontaje.reiniciarCadena();
        return vehiculo;
    }

    /**
     * Metodo que solicita la intervencion de un mecanico aleatorio del sistema de gestion.
     */
    public Mecanico llamarMecanicoAleatorio(GestionTrabajadores gestionTrabajadores)
    {
        Mecanico[] mecanicosDisponibles = gestionTrabajadores.obtenerTodosLosMecanicos();
        Random random = new Random();
        
        if (mecanicosDisponibles.length == 0) 
        {
            throw new NoSuchElementException("No hay mecanicos disponibles en el sistema");
        }
        
        int indiceAleatorio = random.nextInt(mecanicosDisponibles.length);
        Mecanico elegido = mecanicosDisponibles[indiceAleatorio];
    
        return gestionTrabajadores.extraerMecanico(elegido);
    }
    
    /**
     * Metodo que solicita la intervencion del administrador del sistema.
     */
    public AdministradorSistema llamarAdministradorSistema(GestionTrabajadores gestionTrabajadores)
    {
        return gestionTrabajadores.extraerAdministradorSistema();
    }
    
    /**
     * Metodo que devuelve a un trabajador al sistema de gestion de personal,
     * aplicando la logica de ascenso si es un operario o mecanico estandar.
     */
    public void reinsertarTrabajador(GestionTrabajadores gestionTrabajadores, Trabajador trabajador)
    {
        Trabajador trabajadorFinal = trabajador;

        if (trabajador instanceof OperarioEstandar)
        {
            OperarioEstandar estandar = (OperarioEstandar) trabajador;
            if (estandar.getNumeroMontajesRealizados() >= Operario.MONTAJES_OPERARIO_EFICIENTE)
            {
                trabajadorFinal = estandar.ascenderOperarioEficiente();
            }
        }
        else if (trabajador instanceof MecanicoEstandar)
        {
            MecanicoEstandar estandar = (MecanicoEstandar) trabajador;
            if (estandar.getNumeroReparacionesRealizas() >= Mecanico.REPARACIONES_MECANICO_EFICIENTE)
            {
                trabajadorFinal = estandar.ascenderMecanicoExperto();
            }
        }

        gestionTrabajadores.agregar(trabajadorFinal);
    }
    
    /**
     * Metodo que selecciona y asigna los cuatro operarios necesarios para los robots de una cadena.
     */
    public void asignarOperadoresConCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        GestionTrabajadores gestionTrabajadores
        )
    {
        if (gestionTrabajadores.obtenerTodosLosOperarios().length < 4) 
        {
            throw new IllegalStateException("No hay suficientes operarios para la cadena de montaje.");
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

    /**
     * Metodo privado que extrae un operario al azar de la lista de disponibles.
     */
    private Operario extraerOperarioAleatorio(GestionTrabajadores gestion) 
    {
        Operario[] disponibles = gestion.obtenerTodosLosOperarios();
        Random random = new Random();
        Operario elegido = disponibles[random.nextInt(disponibles.length)];
        
        return gestion.extraerOperario(elegido);
    }
    
    /**
     * Metodo que retira a los operarios de la cadena y los reincorpora a la gestion general,
     * realizando el ascenso automatico si han cumplido el cupo de montajes.
     */
    public void extraerOperadoresDeCadenaDeMontaje(
        CadenaMontaje cadenaMontaje, 
        GestionTrabajadores gestionTrabajadores
    ) 
    {
        for (Operario operario : cadenaMontaje.extraerOperarios())
        {
            this.reinsertarTrabajador(gestionTrabajadores, operario);
        }
    }
}