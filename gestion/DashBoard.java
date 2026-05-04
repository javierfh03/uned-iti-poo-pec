package gestion;

import montaje.CadenaMontaje;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;

/**
 * Interfaz que define los accesos a las diferentes cadenas de montaje.
 */
public interface DashBoard
{
    /**
     * Metodo que obtiene la cadena de montaje asignada a turismos.
     */
    public CadenaMontaje<Turismo> getCadenaMontajeTutismos();
    
    /**
     * Metodo que obtiene la cadena de montaje asignada a deportivos.
     */
    public CadenaMontaje<Deportivo> getCadenaMontajeDeportivos();
    
    /**
     * Metodo que obtiene la cadena de montaje asignada a furgonetas.
     */
    public CadenaMontaje<Furgoneta> getCadenaMontajeFurgonetas();
}