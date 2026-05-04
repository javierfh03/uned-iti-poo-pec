package vehiculos;

/**
 * Clase que representa un vehiculo de tipo turismo con cinco plazas.
 */
public class Turismo extends Vehiculo
{
    /**
     * Constructor de la clase que inicializa un turismo con sus componentes especificos.
     */
    public Turismo(
        double peso, 
        double pesoMaximo, 
        String color,
        Motor motor,
        Tapiceria tapiceria,
        Rueda rueda
    )
    {
        super(
            5, // Los turismos por defecto tienen 5 puertas.
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}