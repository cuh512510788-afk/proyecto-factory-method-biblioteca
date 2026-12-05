package mx.com.cuh.biblioteca.productos;

/**
 * ConcreteProduct B:
 * Implementa el envío de alertas cortas por SMS (límite de 160 caracteres).
 */
public class NotificacionSms implements NotificacionPrestamo {
    private static final int LONGITUD_MAXIMA_SMS = 160;
    private final String proveedorPasarela;

    public NotificacionSms(String proveedorPasarela) {
        this.proveedorPasarela = proveedorPasarela;
    }

    @Override
    public String obtenerCanal() {
        return "MENSAJERIA_SMS";
    }

    @Override
    public boolean validarDestino(String destino) {
        if (destino == null) {
            return false;
        }
        String soloDigitos = destino.replaceAll("[^0-9]", "");
        return soloDigitos.length() == 10;
    }

    @Override
    public void enviar(String destino, String asunto, String mensaje) {
        if (!validarDestino(destino)) {
            throw new IllegalArgumentException("Número telefónico inválido (se requieren 10 dígitos): " + destino);
        }
        String textoCompacto = "[" + asunto + "] " + mensaje;
        if (textoCompacto.length() > LONGITUD_MAXIMA_SMS) {
            textoCompacto = textoCompacto.substring(0, LONGITUD_MAXIMA_SMS - 3) + "...";
        }
        System.out.println("   [Canal: " + obtenerCanal() + " | Pasarela: " + proveedorPasarela + "]");
        System.out.println("   * Teléfono: " + destino);
        System.out.println("   * SMS (" + textoCompacto.length() + " chars): " + textoCompacto);
    }
}
