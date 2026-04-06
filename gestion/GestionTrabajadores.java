package gestion;

import java.util.List;
import trabajadores.Trabajador;
import trabajadores.Operario;
import trabajadores.Mecanico;
import trabajadores.AdministradorSistema;
import trabajadores.GestorPlanta;


/**
 * Write a description of interface GestionTrabajadores here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public interface GestionTrabajadores
{
    public void agregar(Trabajador trabajador);
    public Operario extraerOperario();
    public Mecanico extraerMecanico(int numeroReparacionesMinimas);
    public AdministradorSistema extraerAdministradorSistema();
    public GestorPlanta extraerGestorPlanta();
    public Trabajador[] obtenerTodos();
    public Trabajador buscarTrabajadorPorDni(String dni);
    public Operario[] obtenerOperariosOrdenadosAlfabeticamente();
    public Operario[] obtenerOperariosOrdenadosPorProductividad();
}