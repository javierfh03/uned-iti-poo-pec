package montaje;

import java.util.Map;
import java.time.LocalDateTime;
import vehiculos.Vehiculo;

/**
 * Interfaz que define las operaciones para almacenar y consultar el historial de vehiculos construidos.
 */
public interface HistoricoVehiculos<T extends Vehiculo> 
{
    /**
     * Metodo que almacena un vehiculo en el historial con la fecha y hora actual.
     */
    void guardarVehiculo(T vehiculo);

    /**
     * Metodo que recupera todos los vehiculos almacenados en el historial.
     */
    public Map<LocalDateTime, T> obtenerTodos();
}