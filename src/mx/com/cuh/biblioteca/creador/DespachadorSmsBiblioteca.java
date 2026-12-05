package mx.com.cuh.biblioteca.creador;

import mx.com.cuh.biblioteca.productos.NotificacionPrestamo;
import mx.com.cuh.biblioteca.productos.NotificacionSms;

/**
 * ConcreteCreator 2:
 * Variante del creador que selecciona NotificacionSms
 * manteniendo intacto el flujo general de ServicioNotificacionPrestamo.
 */
public class DespachadorSmsBiblioteca extends ServicioNotificacionPrestamo {
    private final String proveedorPasarela;

    public DespachadorSmsBiblioteca(String proveedorPasarela) {
        this.proveedorPasarela = proveedorPasarela;
    }

    @Override
    protected NotificacionPrestamo crearNotificacion() {
        return new NotificacionSms(proveedorPasarela);
    }
}
