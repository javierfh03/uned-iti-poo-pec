package gestion;

import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import trabajadores.Trabajador;
import trabajadores.Operario;
import trabajadores.Mecanico;
import trabajadores.AdministradorSistema;
import trabajadores.GestorPlanta;

/**
 * Clase que gestiona a los trabajadores almacenandolos en memoria.
 */
public class GestionTrabajadoresMemoria implements GestionTrabajadores
{
    private LinkedList<Operario> listaOperarios;
    private LinkedList<Mecanico> listaMecanicos;
    private LinkedList<AdministradorSistema> listaAdministradoresSistema;
    private LinkedList<GestorPlanta> listaGestoresPlanta;
    
    /**
     * Constructor de la clase que inicializa las listas correspondientes a cada tipo de empleado.
     */
    public GestionTrabajadoresMemoria() 
    {
        this.listaOperarios = new LinkedList<Operario>();
        this.listaMecanicos = new LinkedList<Mecanico>();
        this.listaAdministradoresSistema = new LinkedList<AdministradorSistema>();
        this.listaGestoresPlanta = new LinkedList<GestorPlanta>();
    }
    
    /**
     * Metodo que clasifica y anade al trabajador a su lista segun su rol.
     */
    @Override
    public void agregar(Trabajador trabajador) throws IllegalStateException
    {
        if (trabajador instanceof Operario) 
        {
            this.listaOperarios.add((Operario) trabajador);
        } 
        else if (trabajador instanceof Mecanico) 
        {
            this.listaMecanicos.add((Mecanico) trabajador);
        } 
        else if (trabajador instanceof AdministradorSistema) 
        {
            this.listaAdministradoresSistema.add((AdministradorSistema) trabajador);
        } 
        else if (trabajador instanceof GestorPlanta)
        {
            this.listaGestoresPlanta.add((GestorPlanta) trabajador);
        } 
        else 
        {
            throw new IllegalStateException("Trabajador no valido para gestion");
        }
    }
    
    /**
     * Metodo que extrae al operario indicado si este existe en la lista.
     */
    @Override
    public Operario extraerOperario(Operario operario) throws NoSuchElementException
    {
        if (this.listaOperarios.contains(operario)) 
        {
            this.listaOperarios.remove(operario);
            
            return operario;
        }
        
        throw new NoSuchElementException("No existe el mecanico");
    }
    
    /**
     * Metodo que extrae al mecanico indicado si este existe en la lista.
     */
    @Override
    public Mecanico extraerMecanico(Mecanico mecanico) throws NoSuchElementException
    {
        if (this.listaMecanicos.contains(mecanico))
        {
            this.listaMecanicos.remove(mecanico);
            return mecanico;
        }
            
        throw new NoSuchElementException("No existe el mecanico");
    }
        
    /**
     * Metodo que retira y devuelve al primer administrador de sistema disponible.
     */
    @Override
    public AdministradorSistema extraerAdministradorSistema() throws NoSuchElementException
    {
        if (this.listaAdministradoresSistema.isEmpty()) 
        {
            throw new NoSuchElementException("No hay administradores de sistema disponibles");
        }

        return this.listaAdministradoresSistema.poll();
    }
    
    /**
     * Metodo que retira y devuelve al primer gestor de planta disponible.
     */
    @Override
    public GestorPlanta extraerGestorPlanta() throws NoSuchElementException
    {
        if (this.listaGestoresPlanta.isEmpty()) 
        {
            throw new NoSuchElementException("No hay gestores de planta disponibles");
        }

        return this.listaGestoresPlanta.poll(); 
    }
    
    /**
     * Metodo que obtiene la lista completa de todos los trabajadores registrados.
     */
    @Override
    public Trabajador[] obtenerTodosLosTrabajadores()
    {
        LinkedList<Trabajador> listaTotalTrabajadores 
            = new LinkedList<Trabajador>();
            
        listaTotalTrabajadores.addAll(this.listaAdministradoresSistema);
        listaTotalTrabajadores.addAll(this.listaGestoresPlanta);
        listaTotalTrabajadores.addAll(this.listaMecanicos);
        listaTotalTrabajadores.addAll(this.listaOperarios);
            
        return listaTotalTrabajadores.toArray(Trabajador[]::new);
    }
    
    /**
     * Metodo que itera por todo el personal para localizar un registro con un DNI especifico.
     */
    @Override
    public Trabajador buscarTrabajadorPorDni(String dni) throws NoSuchElementException
    {
        LinkedList<Trabajador> trabajadores = new LinkedList<Trabajador>();
        
        trabajadores.addAll(listaOperarios);
        trabajadores.addAll(listaMecanicos);
        trabajadores.addAll(listaAdministradoresSistema);
        trabajadores.addAll(listaGestoresPlanta);
        
        for (Trabajador trabajador : trabajadores)
        {
            if (trabajador.getDni().equals(dni))
            {
                return trabajador;
            }
        }
        
        throw new NoSuchElementException(String.format("Trabajador con DNI %s no existe", dni));
    }
    
    /**
     * Metodo que retorna un arreglo que contiene solo a los operarios.
     */
    @Override
    public Operario[] obtenerTodosLosOperarios()
    {
        return this.listaOperarios.toArray(Operario[]::new);
    }
    
    /**
     * Metodo que retorna un arreglo que contiene solo a los mecanicos.
     */
    @Override
    public Mecanico[] obtenerTodosLosMecanicos()
    {
        return this.listaMecanicos.toArray(Mecanico[]::new);
    }
}