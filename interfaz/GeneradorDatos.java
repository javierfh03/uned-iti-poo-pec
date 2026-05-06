package interfaz;
 
import gestion.GestionTrabajadores;
import gestion.Almacen;
import trabajadores.OperarioEstandar;
import trabajadores.OperarioEficiente;
import trabajadores.GestorPlanta;
import vehiculos.Gasolina;
import vehiculos.Hibrido;
import vehiculos.Electrico;
import vehiculos.Tapiceria;
import vehiculos.Turismo;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import vehiculos.Deportivo;
import vehiculos.Furgoneta;
import vehiculos.RuedaNormal;
import vehiculos.RuedaTodoterreno;
import vehiculos.RuedaDeportiva;
import java.time.LocalDate;
import trabajadores.MecanicoEstandar;
import trabajadores.MecanicoEficiente;
import trabajadores.AdministradorSistema;
 
/**
 * Clase que genera e inyecta los datos iniciales de trabajadores y componentes en el sistema.
 */
public class GeneradorDatos
{
    /**
     * Metodo estatico que inyecta todos los datos iniciales de trabajadores y componentes en los gestores proporcionados.
     */
    public static void inyectarDatos(GestionTrabajadores gestionTrabajadores, Almacen almacen)
    {
        GeneradorDatos.inyectarMecanicosEficientes(gestionTrabajadores);
        GeneradorDatos.inyectarMecanicosEstandar(gestionTrabajadores);
        GeneradorDatos.inyectarOperariosEstandar(gestionTrabajadores);
        GeneradorDatos.inyectarOperariosEficientes(gestionTrabajadores);
        GeneradorDatos.inyectarGestoresPlanta(gestionTrabajadores);
        GeneradorDatos.inyectarAdministradoresDeSistema(gestionTrabajadores);
        GeneradorDatos.inyectarMotores(almacen);
        GeneradorDatos.inyectarRuedas(almacen);
        GeneradorDatos.inyectarTapicerias(almacen);
        GeneradorDatos.inyectarVehiculos(almacen);
    }
    
    /**
     * Metodo estatico que inyecta los gestores de planta en el sistema de gestion de trabajadores.
     */
    private static void inyectarGestoresPlanta(GestionTrabajadores gestionTrabajadores)
    {
        gestionTrabajadores.agregar(new GestorPlanta(
            "Pedro",
            "Garcia Aguado",
            "92921212A",
            "Calle Mayor 12",
            "SS044",
            2500,
            LocalDate.of(2026, 1, 9)
        ));
    }
    
    /**
     * Metodo estatico que inyecta los administradores de sistema en el sistema de gestion de trabajadores.
     */
    private static void inyectarAdministradoresDeSistema(GestionTrabajadores gestionTrabajadores)
    {
        gestionTrabajadores.agregar(new AdministradorSistema(
            "Fari",
            "Jimenez Garcia",
            "92929292F",
            "Calle Fari 19",
            "SS012",
            3000,
            LocalDate.of(2026, 1, 1)
        ));
    }
    
    /**
     * Metodo estatico que inyecta los mecanicos estandar en el sistema de gestion de trabajadores.
     */
    private static void inyectarMecanicosEstandar(GestionTrabajadores gestionTrabajadores)
    {
        MecanicoEstandar mecanicoCercaDeAscender = new MecanicoEstandar(
            "Javier",
            "Ibarra",
            "12345672Z",
            "Calle Mayor 21",
            "SS231",
            1500,
            LocalDate.of(2026, 1, 10)
        );
        
        // Para simular ascenso.
        mecanicoCercaDeAscender.setNumeroReparacionesRealizas(
            MecanicoEstandar.REPARACIONES_MECANICO_EFICIENTE - 1
        );
        
        gestionTrabajadores.agregar(mecanicoCercaDeAscender);
 
        gestionTrabajadores.agregar(new MecanicoEstandar(
            "Francico",
            "Sombolai",
            "23456781Z",
            "Avenida Espania 1",
            "SS232",
            1550,
            LocalDate.of(2026, 10, 4)
        ));
    }
    
    /**
     * Metodo estatico que inyecta los mecanicos eficientes en el sistema de gestion de trabajadores.
     */
    private static void inyectarMecanicosEficientes(GestionTrabajadores gestionTrabajadores)
    {
        gestionTrabajadores.agregar(new MecanicoEficiente(
            "Juan",
            "Fraga",
            "12115672Z",
            "Calle Mayor 22",
            "SS112",
            1800,
            LocalDate.of(2026, 1, 10)
        ));
 
        gestionTrabajadores.agregar(new MecanicoEficiente(
            "Choche",
            "Jaka",
            "2322781Z",
            "Avenida Espania 11",
            "SS222",
            1800,
            LocalDate.of(2026, 10, 4)
        ));
    }
 
    /**
     * Metodo estatico que inyecta los operarios estandar en el sistema de gestion de trabajadores.
     */
    private static void inyectarOperariosEstandar(GestionTrabajadores gestionTrabajadores)
    {
        OperarioEstandar operarioCercaDeAscender = new OperarioEstandar(
            "Juan",
            "Perez Garcia",
            "12345678A",
            "Calle Mayor 1",
            "SS001",
            1500,
            LocalDate.of(2026, 1, 10)
        );
        
        // Para simular ascenso.
        operarioCercaDeAscender.setNumeroMontajesRealizados(
            OperarioEstandar.MONTAJES_OPERARIO_EFICIENTE - 1
        );
        
        gestionTrabajadores.agregar(operarioCercaDeAscender);
 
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
    
    /**
     * Metodo estatico que inyecta los operarios eficientes en el sistema de gestion de trabajadores.
     */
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
    
    /**
     * Metodo estatico que inyecta los motores iniciales en el almacen.
     */
    private static void inyectarMotores(Almacen almacen)
    {
        almacen.agregarMotor(new Gasolina(2.0, 150.0, 4));
        almacen.agregarMotor(new Hibrido(1.2, 90.0, 3));
        almacen.agregarMotor(new Electrico(4.0, 450.0, 8));
    }
 
    /**
     * Metodo estatico que inyecta las tapicerias iniciales en el almacen.
     */
    private static void inyectarTapicerias(Almacen almacen)
    {
        almacen.agregarTapiceria(Tapiceria.ALCANTARA);
        almacen.agregarTapiceria(Tapiceria.CUERO);
        almacen.agregarTapiceria(Tapiceria.TELA);
    }
 
    /**
     * Metodo estatico que inyecta las ruedas iniciales en el almacen.
     */
    private static void inyectarRuedas(Almacen almacen)
    {
        almacen.agregarRueda(new RuedaNormal(205, 16, 615, 210));
        almacen.agregarRueda(new RuedaDeportiva(275, 20, 750, 320));
        almacen.agregarRueda(new RuedaTodoterreno(285, 18, 1320, 170));    
    }
    
    /**
     * Metodo estatico que inyecta los vehiculos iniciales en el almacen.
     */
    private static void inyectarVehiculos(Almacen almacen)
    {
        almacen.agregarVehiculo(
            new Turismo(
                1250.0, 
                1850.0, 
                "Gris", 
                new Gasolina(1.4, 110.0, 4),
                Tapiceria.ALCANTARA,
                new RuedaNormal(205, 16, 615, 210)
            )
        );
 
        almacen.agregarVehiculo(
            new Deportivo(
                1250.0, 
                1850.0, 
                "Gris", 
                new Gasolina(1.4, 110.0, 4),
                Tapiceria.CUERO,
                new RuedaNormal(205, 16, 615, 210)
            )
        );
    
        almacen.agregarVehiculo(
            new Furgoneta(
                1250.0, 
                1850.0, 
                "Gris", 
                new Gasolina(1.4, 110.0, 4),
                Tapiceria.TELA,
                new RuedaNormal(205, 16, 615, 210)
            )
        );
    }
}
