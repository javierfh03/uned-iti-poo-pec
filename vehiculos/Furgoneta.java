package vehiculos;


/**
 * Clase que representa un vehiculo de tipo furgoneta con tres plazas.
 */
public class Furgoneta extends Vehiculo
{
    /**
     * Constructor de la clase que inicializa una furgoneta con sus componentes especificos.
     */
    public Furgoneta(
        double peso, 
        double pesoMaximo, 
        String color,
        Motor motor,
        Tapiceria tapiceria,
        Rueda rueda
    )
    {
        super(
            3, // Las furgonetas por defecto tienen 3 puertas.
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}