package montaje;

import java.util.Map;
import java.time.LocalDateTime;
import vehiculos.Vehiculo;

/**
 * Write a description of class HistoricoVehiculos here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public interface HistoricoVehiculos<T extends Vehiculo> 
{
    /**
     * Almacena un vehiculo en el historial con la fecha y hora actual.
     */
    void guardarVehiculo(T vehiculo);

    /**
     * Recupera todos los vehiculos construidos.
     */
    public Map<LocalDateTime, T> obtenerTodos();
}