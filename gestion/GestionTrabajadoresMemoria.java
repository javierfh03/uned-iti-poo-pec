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
 * Write a description of class GestionTrabajadoresMemoria here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GestionTrabajadoresMemoria implements GestionTrabajadores
{
    private LinkedList<Operario> listaOperarios;
    private LinkedList<Mecanico> listaMecanicos;
    private LinkedList<AdministradorSistema> listaAdministradoresSistema;
    private LinkedList<GestorPlanta> listaGestoresPlanta;
    
    public GestionTrabajadoresMemoria() {
        this.listaOperarios = new LinkedList<Operario>();
        this.listaMecanicos = new LinkedList<Mecanico>();
        this.listaAdministradoresSistema = new LinkedList<AdministradorSistema>();
        this.listaGestoresPlanta = new LinkedList<GestorPlanta>();
    }
    
    public void agregar(Trabajador trabajador)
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
    
    public Operario extraerOperario(Operario operario) 
    {
        if (this.listaOperarios.contains(operario)) 
        {
            this.listaOperarios.remove(operario);
            
            return operario;
        }
        
        throw new NoSuchElementException("No existe el mecanico");
    }
    
    public Mecanico extraerMecanico(Mecanico mecanico) 
    {
        if (this.listaMecanicos.contains(mecanico)) 
        {
            this.listaMecanicos.remove(mecanico);
            return mecanico;
        }
            
        throw new NoSuchElementException("No existe el mecanico");
    }
        
    public AdministradorSistema extraerAdministradorSistema()
    {
        if (this.listaAdministradoresSistema.isEmpty()) 
        {
            throw new NoSuchElementException("No hay administradores de sistema disponibles");
        }

        return this.listaAdministradoresSistema.poll();
    }
    
    public GestorPlanta extraerGestorPlanta()
    {
        if (this.listaGestoresPlanta.isEmpty()) 
        {
            throw new NoSuchElementException("No hay gestores de planta disponibles");
        }

        return this.listaGestoresPlanta.poll(); 
    }
    
    public Trabajador[] obtenerTodos()
    {
        LinkedList<Trabajador> listaTotalTrabajadores 
            = new LinkedList<Trabajador>();
            
        listaTotalTrabajadores.addAll(this.listaAdministradoresSistema);
        listaTotalTrabajadores.addAll(this.listaGestoresPlanta);
        listaTotalTrabajadores.addAll(this.listaMecanicos);
        listaTotalTrabajadores.addAll(this.listaOperarios);
            
        return listaTotalTrabajadores.toArray(Trabajador[]::new);
    }
    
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
    
    public Operario[] obtenerTodosLosOperarios()
    {
        return this.listaOperarios.toArray(Operario[]::new);
    }
    
    public Mecanico[] obtenerTodosLosMecanicos()
    {
        return this.listaMecanicos.toArray(Mecanico[]::new);
    }
}