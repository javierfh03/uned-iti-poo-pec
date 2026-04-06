package interfaz;

import gestion.GestionTrabajadores;
import gestion.Almacen;
import trabajadores.OperarioEstandar;
import trabajadores.OperarioEficiente;
import java.time.LocalDate;

/**
 * Write a description of class GenerarDatos here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GeneradorDatos
{
    public static void inyectarDatos(GestionTrabajadores gestionTrabajadores, Almacen almacen)
    {
        GeneradorDatos.inyectarOperariosEstandar(gestionTrabajadores);
        GeneradorDatos.inyectarOperariosEficientes(gestionTrabajadores);
    }
    
    private static void inyectarOperariosEstandar(GestionTrabajadores gestionTrabajadores)
    {
        gestionTrabajadores.agregar(new OperarioEstandar(
            "Juan",
            "Perez Garcia",
            "12345678A",
            "Calle Mayor 1",
            "SS001",
            1500,
            LocalDate.of(2026, 1, 10)
        ));

        gestionTrabajadores.agregar(new OperarioEstandar(
            "Carlos",
            "Lopez Martinez",
            "23456789B",
            "Avenida Espania 23",
            "SS002",
            1550,
            LocalDate.of(2026, 10, 4)
        ));
        
        gestionTrabajadores.agregar(new OperarioEstandar(
            "Pedro",
            "Ramirez Torres",
            "56781234E",
            "Calle Andalucia 10",
            "SS009",
            1500,
            LocalDate.of(2026, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEstandar(
            "Alberto",
            "Santos Lopez",
            "67892345F",
            "Calle Granada 22",
            "SS010",
            1520,
            LocalDate.of(2026, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEstandar(
            "Raul",
            "Jimenez Castro",
            "78903456G",
            "Calle Sevilla 8",
            "SS011",
            1480,
            LocalDate.of(2026, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEstandar(
            "Sergio",
            "Moreno Diaz",
            "89014567H",
            "Calle Valencia 15",
            "SS012",
            1530,
            LocalDate.of(2026, 4, 1)
        ));

    }
    
    private static void inyectarOperariosEficientes(GestionTrabajadores gestionTrabajadores)
    {
        gestionTrabajadores.agregar(new OperarioEficiente(
            "Luis",
            "Gomez Sanchez",
            "34567890C",
            "Calle Sol 45",
            "SS003",
            1800,
            LocalDate.of(2016, 4, 1)
        ));

        gestionTrabajadores.agregar(new OperarioEficiente(
            "Miguel",
            "Fernandez Ruiz",
            "45678901D",
            "Calle Luna 12",
            "SS004",
            1850,
            LocalDate.of(2016, 4, 1)
        ));

        gestionTrabajadores.agregar(new OperarioEficiente(
            "Diego",
            "Navarro Ruiz",
            "90125678J",
            "Avenida Madrid 3",
            "SS013",
            1900,
            LocalDate.of(2016, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEficiente(
            "Jorge",
            "Ortega Molina",
            "11236789K",
            "Calle Toledo 18",
            "SS014",
            1950,
            LocalDate.of(2016, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEficiente(
            "Ivan",
            "Reyes Delgado",
            "22347890L",
            "Calle Burgos 6",
            "SS015",
            2000,
            LocalDate.of(2016, 4, 1)
        ));
        
        gestionTrabajadores.agregar(new OperarioEficiente(
            "Ruben",
            "Vega Herrera",
            "33458901M",
            "Calle Leon 9",
            "SS016",
            1920,
            LocalDate.of(2016, 4, 1)
        ));
    }
}