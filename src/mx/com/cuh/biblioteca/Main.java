package mx.com.cuh.biblioteca;

import java.time.LocalDate;
import mx.com.cuh.biblioteca.creador.DespachadorCorreoBiblioteca;
import mx.com.cuh.biblioteca.creador.DespachadorSmsBiblioteca;
import mx.com.cuh.biblioteca.creador.ServicioNotificacionPrestamo;

/**
 * Cliente del patrón Factory Method:
 * Ejecuta el mismo flujo estable de notificación utilizando dos creadores
 * concretos distintos (Correo Electrónico y SMS), sin acoplarse a las clases
 * concretas de producto.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println(" DEMOSTRACIÓN DE FACTORY METHOD: NOTIFICACIONES DE PRÉSTAMO EN BIBLIOTECA");
        System.out.println("=========================================================================\n");

        LocalDate fechaVencimiento = LocalDate.now().plusDays(2);

        // Variante 1: Creador concreto para Correo Electrónico
        ServicioNotificacionPrestamo servicioCorreo =
                new DespachadorCorreoBiblioteca("smtp.biblioteca.cuh.edu.mx");

        servicioCorreo.notificarVencimientoPrestamo(
                "PREST-2026-104",
                "Ana Sofía Hernández",
                "Patrones de Diseño: Elementos de Software Reutilizable",
                "ana.hernandez@estudiante.cuh.edu.mx",
                fechaVencimiento
        );

        System.out.println("-------------------------------------------------------------------------\n");

        // Variante 2: Creador concreto para Mensajería SMS (mismo flujo estable)
        ServicioNotificacionPrestamo servicioSms =
                new DespachadorSmsBiblioteca("GatewaySMS-Telcel");

        servicioSms.notificarVencimientoPrestamo(
                "PREST-2026-105",
                "Luis Fernando Ramírez",
                "Cien años de soledad",
                "771-234-5678",
                fechaVencimiento
        );
    }
}
