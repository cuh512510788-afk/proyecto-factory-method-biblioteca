package mx.com.cuh.biblioteca.productos;

/**
 * Interfaz Product del patrón Factory Method:
 * Define el contrato común para cualquier canal de notificación de préstamo
 * utilizado por el flujo estable del creador base.
 */
public interface NotificacionPrestamo {
    String obtenerCanal();

    boolean validarDestino(String destino);

    void enviar(String destino, String asunto, String mensaje);
}
