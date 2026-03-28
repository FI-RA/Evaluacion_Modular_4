package AppEmpresa;

/**
 * Clase abstracta base que define el contrato para todos los servicios de la empresa.
 * Permite que diferentes tipos de servicios (Internet, TV, etc.) implementen
 * su propia lógica de obtención de costos.
 */
public abstract class Servicios {
    /**
     * Obtiene el costo base del servicio.
     * @return El costo mensual del servicio como un valor entero.
     */
    public abstract int getCosto();
}

/**
 * Representa el servicio de conexión a Internet.
 */
class Internet extends Servicios {
    /** Costo base mensual predefinido para el servicio de Internet. */
    int costoMensual = 1000;

    /**
     * Implementación del costo para el servicio de Internet.
     * @return El valor almacenado en costoMensual.
     */
    @Override
    public int getCosto() {
        return costoMensual;
    }
}

/**
 * Representa el servicio de telefonía fija o móvil.
 */
class Telefonia extends Servicios {
    /** Costo base mensual predefinido para el servicio de telefonía. */
    int costoMensual = 2000;

    /**
     * Implementación del costo para el servicio de telefonía.
     * @return El valor almacenado en costoMensual.
     */
    @Override
    public int getCosto() {
        return costoMensual;
    }
}

/**
 * Representa el servicio de televisión por cable o satélite.
 */
class Television extends Servicios {
    /** Costo base mensual predefinido para el servicio de televisión. */
    int costoMensual = 3000;

    /**
     * Implementación del costo para el servicio de televisión.
     * @return El valor almacenado en costoMensual.
     */
    @Override
    public int getCosto() {
        return costoMensual;
    }
}

/**
 * Clase encargada de consolidar los gastos de los diferentes servicios.
 * Coordina el cálculo final y dispara notificaciones mediante un sistema externo.
 */
class CostoTotal {
    /** Dependencia encargada de gestionar las alertas o mensajes del sistema. */
    private Notificator notificator;

    /**
     * Constructor que inyecta la dependencia del notificador.
     * @param notificator Instancia de la interfaz Notificator (puede ser un Mock en pruebas).
     */
    public CostoTotal(Notificator notificator) {
        this.notificator = notificator;
    }

    /**
     * Calcula la suma total de tres servicios y notifica el resultado.
     * @param t Costo del servicio de Televisión.
     * @param i Costo del servicio de Internet.
     * @param tf Costo del servicio de Telefonía.
     * @return La sumatoria total de los tres costos ingresados.
     */
    public int costoTotal(int t, int i, int tf) {
        int total = t + i + tf;
        notificator.enviarNotificacion("Total: " + total);
        return total;
    }
}