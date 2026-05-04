package vehiculos;

/**
 * Clase que representa un vehiculo de tipo deportivo con dos plazas.
 */
public class Deportivo extends Vehiculo
{
    /**
     * Constructor de la clase que inicializa un deportivo con sus componentes especificos.
     */
    public Deportivo(
        double peso, 
        double pesoMaximo, 
        String color,
        Motor motor,
        Tapiceria tapiceria,
        Rueda rueda
    )
    {
        super(
            2, // Los deportivos por defecto tienen 2 puertas.
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}