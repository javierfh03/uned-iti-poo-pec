package montaje;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import vehiculos.Vehiculo;

/**
 * Clase que implementa el historico de vehiculos almacenando los registros en memoria.
 */
public class HistoricoVehiculosMemoria<T extends Vehiculo> implements HistoricoVehiculos<T> 
{
    private Map<LocalDateTime, T> memoria;

    /**
     * Constructor de la clase que inicializa el mapa de almacenamiento en memoria.
     */
    public HistoricoVehiculosMemoria() 
    {
        this.memoria = new HashMap<>();
    }

    /**
     * Metodo que almacena un vehiculo en el mapa de memoria con la fecha y hora actual como clave.
     */
    @Override
    public void guardarVehiculo(T vehiculo) 
    {
        this.memoria.put(LocalDateTime.now(), vehiculo);
    }

    /**
     * Metodo que retorna una copia del mapa con todos los vehiculos almacenados en memoria.
     */
    @Override
    public Map<LocalDateTime, T> obtenerTodos() 
    {
        return new HashMap<>(this.memoria);
    }
}