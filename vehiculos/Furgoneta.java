package vehiculos;


/**
 * Write a description of class Furgoneta here.
 *
 * @author ffraga15
 * @version 1.0
 */
public class Furgoneta extends Vehiculo
{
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
            3, 
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}