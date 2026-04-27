package gestion;

import montaje.CadenaMontaje;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;


/**
 * Write a description of class DashBoardMemoria here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DashBoardMemoria implements DashBoard
{
    private CadenaMontaje<Turismo> cadenaMontajeTutismos;
    private CadenaMontaje<Deportivo> cadenaMontajeDeportivos;
    private CadenaMontaje<Furgoneta> cadenaMontajeFurgonetas;
    
    public DashBoardMemoria()
    {
        this.cadenaMontajeTutismos = new CadenaMontaje<Turismo>();
        this.cadenaMontajeDeportivos = new CadenaMontaje<Deportivo>();
        this.cadenaMontajeFurgonetas = new CadenaMontaje<Furgoneta>();
    }
    
    public CadenaMontaje<Turismo> getCadenaMontajeTutismos()
    {
        return this.cadenaMontajeTutismos;
    }    
    
    public CadenaMontaje<Deportivo> getCadenaMontajeDeportivos()
    {
        return this.cadenaMontajeDeportivos;
    }
    
    public CadenaMontaje<Furgoneta> getCadenaMontajeFurgonetas()
    {
        return this.cadenaMontajeFurgonetas;
    }
}