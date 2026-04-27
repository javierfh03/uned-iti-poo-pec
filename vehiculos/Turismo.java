package vehiculos;


/**
 * Write a description of class Biplaza here.
 *
 * @author ffraga15
 * @version 1.0
 */
public class Turismo extends Vehiculo
{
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
            5, 
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}