package gestion;

import montaje.CadenaMontaje;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;


/**
 * Write a description of interface DashBoard here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public interface DashBoard
{
    public CadenaMontaje<Deportivo> getCadenaMontajeTutismos();
    public CadenaMontaje<Turismo> getCadenaMontajeDeportivos();
    public CadenaMontaje<Furgoneta> getCadenaMontajeFurgonetas();
}