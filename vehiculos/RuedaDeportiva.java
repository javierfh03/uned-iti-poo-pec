package vehiculos;

/**
 * Clase que representa una rueda disenada para uso deportivo y altas velocidades.
 */
public class RuedaDeportiva extends Rueda
{
    /**
     * Constructor de la clase que inicializa las dimensiones y capacidades de la rueda deportiva.
     */
    public RuedaDeportiva(
        int ancho,
        int diametroLlantaPulgadas, 
        int indiceCargaKg, 
        int codigoVelocidadKmH
    )
    {
        super(ancho, diametroLlantaPulgadas, indiceCargaKg, codigoVelocidadKmH);
    }
}