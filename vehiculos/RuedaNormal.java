package vehiculos;

/**
 * Clase que representa una rueda disenada para uso estandar y diario.
 */
public class RuedaNormal extends Rueda
{
    /**
     * Constructor de la clase que inicializa las dimensiones y capacidades de la rueda normal.
     */
    public RuedaNormal(
        int ancho, 
        int diametroLlantaPulgadas, 
        int indiceCargaKg, 
        int codigoVelocidadKmH
    )
    {
        super(ancho, diametroLlantaPulgadas, indiceCargaKg, codigoVelocidadKmH);
    }
}