package vehiculos;

/**
 * Clase que representa una rueda disenada para circular por terrenos dificiles.
 */
public class RuedaTodoterreno extends Rueda
{
    /**
     * Constructor de la clase que inicializa las dimensiones y capacidades de la rueda todoterreno.
     */
    public RuedaTodoterreno(
        int ancho, 
        int diametroLlantaPulgadas, 
        int indiceCargaKg, 
        int codigoVelocidadKmH
    )
    {
        super(ancho, diametroLlantaPulgadas, indiceCargaKg, codigoVelocidadKmH);
    }
}