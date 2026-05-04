package gestion;

import montaje.CadenaMontaje;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import montaje.HistoricoVehiculosMemoria;

/**
 * Clase que implementa el panel de control para gestionar las cadenas de montaje en memoria.
 */
public class DashBoardMemoria implements DashBoard
{
    private CadenaMontaje<Turismo> cadenaMontajeTutismos;
    private CadenaMontaje<Deportivo> cadenaMontajeDeportivos;
    private CadenaMontaje<Furgoneta> cadenaMontajeFurgonetas;
    
    /**
     * Constructor de la clase que inicializa las cadenas de montaje con su respectivo historico.
     */
    public DashBoardMemoria()
    {
        this.cadenaMontajeTutismos = new CadenaMontaje<Turismo>(new HistoricoVehiculosMemoria());
        this.cadenaMontajeDeportivos = new CadenaMontaje<Deportivo>(new HistoricoVehiculosMemoria());
        this.cadenaMontajeFurgonetas = new CadenaMontaje<Furgoneta>(new HistoricoVehiculosMemoria());
    }
    
    /**
     * Metodo que devuelve la referencia a la cadena de turismos.
     */
    @Override
    public CadenaMontaje<Turismo> getCadenaMontajeTutismos()
    {
        return this.cadenaMontajeTutismos;
    }    
    
    /**
     * Metodo que devuelve la referencia a la cadena de deportivos.
     */
    @Override
    public CadenaMontaje<Deportivo> getCadenaMontajeDeportivos()
    {
        return this.cadenaMontajeDeportivos;
    }
    
    /**
     * Metodo que devuelve la referencia a la cadena de furgonetas.
     */
    @Override
    public CadenaMontaje<Furgoneta> getCadenaMontajeFurgonetas()
    {
        return this.cadenaMontajeFurgonetas;
    }
}