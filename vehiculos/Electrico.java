package vehiculos;

/**
 * Clase que representa un motor de tipo electrico.
 */
public class Electrico extends Motor
{
    /**
     * Constructor de la clase que inicializa las propiedades del motor electrico.
     */
    public Electrico (double cilindarda, double potencia, int numeroCilindros)
    {
        super(cilindarda, potencia, numeroCilindros);
    }
}