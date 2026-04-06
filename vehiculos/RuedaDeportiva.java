package vehiculos;


/**
 * Write a description of class RuedaDeportiva here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class RuedaDeportiva extends Rueda
{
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