package vehiculos;


/**
 * Write a description of class Rueda here.
 *
 * @author ffraga15
 * @version 1.0
 */
public abstract class Rueda
{
    private int ancho;
    private int diametroLlantaPulgadas;
    private int indiceCargaMaxima;
    private int codigoVelocidadenKilometrosHora;

    public Rueda(
        int ancho, 
        int diametroLlantaPulgadas, 
        int indiceCargaKg, 
        int codigoVelocidadKmH
    )
    {
        this.ancho = ancho;
        this.diametroLlantaPulgadas = diametroLlantaPulgadas;
        this.indiceCargaMaxima = indiceCargaMaxima;
        this.codigoVelocidadenKilometrosHora = codigoVelocidadenKilometrosHora;
    }
}