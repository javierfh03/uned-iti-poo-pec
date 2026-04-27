package gestion;

import vehiculos.Vehiculo;
import vehiculos.Furgoneta;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Motor;
import vehiculos.Tapiceria;
import vehiculos.Rueda;

/**
 * Write a description of class Almacen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public interface Almacen
{
    public void agregarVehiculo(Vehiculo vehiculo);
    public void agregarMotor(Motor motor);
    public void agregarTapiceria(Tapiceria tapiceria);
    public void agregarRueda(Rueda rueda);
    public Motor extraerMotor(Motor motor);
    public Tapiceria extraerTapiceria(Tapiceria tapiceria);
    public Rueda extraerRueda(Rueda rueda);
    public Furgoneta extraerFurgoneta(Furgoneta furgoneta);
    public Turismo extraerTurismo(Turismo turismo);
    public Deportivo extraerDeportivo(Deportivo deportivo);
    public Motor[] obtenerMotores();
    public Tapiceria[] obtenerTapicerias();
    public Rueda[] obtenerRuedas();
    public Vehiculo[] obtenerVehiculos();
    public Furgoneta[] obtenerFurgonetas();
    public Turismo[] obtenerTurismos();
    public Deportivo[] obtenerDeportivos();
}