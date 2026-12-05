package mx.com.cuh.biblioteca.creador;

import mx.com.cuh.biblioteca.productos.NotificacionCorreoElectronico;
import mx.com.cuh.biblioteca.productos.NotificacionPrestamo;

/**
 * ConcreteCreator 1:
 * Variante del creador que selecciona NotificacionCorreoElectronico
 * sin alterar el flujo estable definido en ServicioNotificacionPrestamo.
 */
public class DespachadorCorreoBiblioteca extends ServicioNotificacionPrestamo {
    private final String servidorSmtp;

    public DespachadorCorreoBiblioteca(String servidorSmtp) {
        this.servidorSmtp = servidorSmtp;
    }

    @Override
    protected NotificacionPrestamo crearNotificacion() {
        return new NotificacionCorreoElectronico(servidorSmtp);
    }
}
