package montaje;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import vehiculos.Vehiculo;

/**
 * Write a description of class HistoricoVehiculosMemoria here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HistoricoVehiculosMemoria<T extends Vehiculo> implements HistoricoVehiculos<T> 
{
    private Map<LocalDateTime, T> memoria;

    public HistoricoVehiculosMemoria() {
        this.memoria = new HashMap<>();
    }

    @Override
    public void guardarVehiculo(T vehiculo) {
        this.memoria.put(LocalDateTime.now(), vehiculo);
    }

    @Override
    public Map<LocalDateTime, T> obtenerTodos() {
        return new HashMap<>(this.memoria);
    }
}