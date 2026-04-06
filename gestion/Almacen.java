package gestion;

import vehiculos.Vehiculo;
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
    public Motor extraerMotor();
    public Tapiceria extraerTapiceria();
    public Rueda extraerRueda();
    public Vehiculo extraerVehiculo();
    public Motor[] obtenerMotores();
    public Tapiceria[] obtenerTapicerias();
    public Rueda[] obtenerRuedas();
    public Vehiculo[] obtenerVehiculos();
}