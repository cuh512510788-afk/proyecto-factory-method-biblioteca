package mx.com.cuh.biblioteca.creador;

import java.time.LocalDate;
import mx.com.cuh.biblioteca.productos.NotificacionPrestamo;

/**
 * Clase Creadora Base (Creator) del patrón Factory Method:
 * Mantiene estable el flujo general de notificación de préstamos operando
 * únicamente contra la interfaz NotificacionPrestamo, y delega a las subclases
 * la creación del producto concreto mediante crearNotificacion().
 */
public abstract class ServicioNotificacionPrestamo {

    /**
     * Método de Fábrica (Factory Method):
     * Cada variante creadora concreta decide qué implementación de
     * NotificacionPrestamo instanciar.
     */
    protected abstract NotificacionPrestamo crearNotificacion();

    /**
     * Flujo general estable: no depende de ninguna clase concreta de producto.
     */
    public final void notificarVencimientoPrestamo(
            String folioPrestamo,
            String nombreLector,
            String tituloLibro,
            String contactoDestino,
            LocalDate fechaLimiteDevolucion) {
        if (folioPrestamo == null || folioPrestamo.isBlank() || nombreLector == null || nombreLector.isBlank()) {
            throw new IllegalArgumentException("Los datos básicos del préstamo y del lector son obligatorios.");
        }

        // 1. Obtener el producto a través del Factory Method polimórfico
        NotificacionPrestamo notificacion = crearNotificacion();

        // 2. Preparar contenido estandarizado del flujo estable
        String asunto = "Recordatorio Biblioteca - Folio " + folioPrestamo;
        String mensaje = "Estimado(a) " + nombreLector
                + ", el ejemplar \"" + tituloLibro
                + "\" vence el " + fechaLimiteDevolucion + ". Por favor gestione su devolución o renovación.";

        // 3. Ejecutar el envío utilizando exclusivamente la interfaz NotificacionPrestamo
        System.out.println(">> Ejecutando flujo estable con creador: " + this.getClass().getSimpleName());
        notificacion.enviar(contactoDestino, asunto, mensaje);
        System.out.println(">> Estado: Despacho completado exitosamente vía [" + notificacion.obtenerCanal() + "].\n");
    }
}
