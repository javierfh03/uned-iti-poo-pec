package vehiculos;


/**
 * Write a description of class Deportivo here.
 *
 * @author ffraga15
 * @version 1.0
 */
public class Deportivo extends Vehiculo
{
    public Deportivo(
        double peso, 
        double pesoMaximo, 
        String color,
        Motor motor,
        Tapiceria tapiceria,
        Rueda rueda
    )
    {
        super(
            2, 
            peso, 
            pesoMaximo, 
            color, 
            motor, 
            tapiceria, 
            rueda
        );
    }
}