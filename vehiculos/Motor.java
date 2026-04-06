package vehiculos;


/**
 * Write a description of class Motor here.
 *
 * @author ffraga15
 * @version 1.0
 */
public abstract class Motor
{
    protected double cilindarda;
    protected double potencia;
    protected int numeroCilindros;
    
    public Motor (double cilindarda, double potencia, int numeroCilindros) 
    {
        this.cilindarda = cilindarda;
        this.potencia = potencia;
        this.numeroCilindros = numeroCilindros;
    }
}