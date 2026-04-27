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
    
    public int getAncho()
    {
        return this.ancho;
    }

    public int getDiametroLlantaPulgadas() 
    {
        return this.diametroLlantaPulgadas;
    }

    public int getIndiceCargaKg() 
    {
        return this.indiceCargaMaxima;
    }

    public int getCodigoVelocidadKmH() 
    {
        return this.codigoVelocidadenKilometrosHora;
    }

    public String toString()
    {
        return String.format(
            "Rueda: %s - Ancho: %d mm - Diametro: %d\" - Indice Carga: %d Kg - Cod. Velocidad: %d Km/h",
            this.getClass().getSimpleName(),
            this.ancho,
            this.diametroLlantaPulgadas,
            this.indiceCargaMaxima,
            this.codigoVelocidadenKilometrosHora
        );
    }
}