package mx.com.cuh.biblioteca.productos;

/**
 * ConcreteProduct A:
 * Implementa el envío de notificaciones de préstamo mediante correo electrónico institucional.
 */
public class NotificacionCorreoElectronico implements NotificacionPrestamo {
    private final String servidorSmtp;

    public NotificacionCorreoElectronico(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    public String obtenerCanal() {
        return "CORREO_ELECTRONICO";
    }

    @Override
    public boolean validarDestino(String destino) {
        return destino != null && destino.contains("@") && destino.contains(".");
    }

    @Override
    public void enviar(String destino, String asunto, String mensaje) {
        if (!validarDestino(destino)) {
            throw new IllegalArgumentException("Dirección de correo inválida: " + destino);
        }
        System.out.println("   [Canal: " + obtenerCanal() + " | Servidor: " + servidorSmtp + "]");
        System.out.println("   * Para:    " + destino);
        System.out.println("   * Asunto:  " + asunto);
        System.out.println("   * Cuerpo:  " + mensaje);
    }
}
