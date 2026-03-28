package AppEmpresa;

/**
 * Interfaz que define el contrato para el sistema de notificaciones de la empresa.
 * Permite desacoplar la lógica de negocio del medio de envío final
 * (Consola, Email, SMS, Mocks de prueba, etc.).
 */
public interface Notificator {

    /**
     * Procesa y envía un mensaje de notificación basado en los eventos del sistema.
     * * @param mensaje El contenido de texto que se desea comunicar o registrar.
     * @return {@code true} si la notificación se procesó y envió correctamente;
     * {@code false} en caso de error en el canal de comunicación.
     */
    boolean enviarNotificacion(String mensaje);
}