package gestion;

import java.util.List;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import trabajadores.Trabajador;
import trabajadores.Operario;
import trabajadores.Mecanico;
import trabajadores.AdministradorSistema;
import trabajadores.GestorPlanta;
import java.util.Iterator;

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
    
    public Operario extraerOperario() 
    {
        if (this.listaOperarios.isEmpty()) 
        {
            throw new NoSuchElementException("No hay operarios disponibles");
        }

        return this.listaOperarios.poll(); 
    }
    
    public Mecanico extraerMecanico(int numeroReparacionesMinimas)
    {
        Iterator<Mecanico> iterador = this.listaMecanicos.iterator();
        
        if (this.listaMecanicos.isEmpty()) 
        {
            throw new NoSuchElementException("No hay mecanicos disponibles");
        }
        

        while (iterador.hasNext()) 
        {
            Mecanico mecanico = iterador.next();
            
            if (mecanico.getNumeroReparacionesRealizas() >= numeroReparacionesMinimas) {
                iterador.remove();
                return mecanico;
            }
        }

        throw new NoSuchElementException(
            String.format("No hay mecanicos disponibles con %d reparaciones", numeroReparacionesMinimas)
        );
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
    
    public Operario[] obtenerOperariosOrdenadosAlfabeticamente()
    {
        return listaOperarios.toArray(Operario[]::new);       
    }
        
    public Operario[] obtenerOperariosOrdenadosPorProductividad()
    {
        return listaOperarios.toArray(Operario[]::new);       
    }
}