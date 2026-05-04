package vehiculos;

/**
 * Clase abstracta que define las propiedades fisicas y limites de una rueda.
 */
public abstract class Rueda
{
    private int ancho;
    private int diametroLlantaPulgadas;
    private int indiceCargaMaxima;
    private int codigoVelocidadenKilometrosHora;

    /**
     * Constructor de la clase que inicializa las dimensiones y capacidades de la rueda.
     */
    public Rueda(
        int ancho, 
        int diametroLlantaPulgadas, 
        int indiceCargaKg, 
        int codigoVelocidadKmH
    )
    {
        this.ancho = ancho;
        this.diametroLlantaPulgadas = diametroLlantaPulgadas;
        this.indiceCargaMaxima = indiceCargaKg;
        this.codigoVelocidadenKilometrosHora = codigoVelocidadKmH;
    }
    
    /**
     * Metodo que retorna el ancho de la rueda en milimetros.
     */
    public int getAncho()
    {
        return this.ancho;
    }

    /**
     * Metodo que retorna el diametro de la llanta en pulgadas.
     */
    public int getDiametroLlantaPulgadas() 
    {
        return this.diametroLlantaPulgadas;
    }

    /**
     * Metodo que retorna el indice de carga maxima que soporta la rueda.
     */
    public int getIndiceCargaKg() 
    {
        return this.indiceCargaMaxima;
    }

    /**
     * Metodo que retorna el codigo de velocidad maxima permitida en Km/h.
     */
    public int getCodigoVelocidadKmH() 
    {
        return this.codigoVelocidadenKilometrosHora;
    }

    /**
     * Metodo que genera una representacion en texto de las especificaciones de la rueda.
     */
    @Override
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