package AppEmpresa;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

/**
 * Suite principal de ejecución de pruebas para el módulo de Facturación.
 * Esta clase agrupa múltiples clases de prueba para ser ejecutadas en conjunto,
 * facilitando la validación del sistema completo con un solo punto de entrada.
 */
@Suite
@SuiteDisplayName("Suite Completa de Facturación de Empresa")
@SelectClasses({
        CostoTotalTest.class
})
public class SuiteAppEmpresa {
    // Clase contenedora para la configuración de la suite de JUnit 5.
}

/**
 * Pruebas unitarias para la clase {@link CostoTotal}.
 * Utiliza {@link MockitoExtension} para la gestión automática de objetos simulados (Mocks).
 */
@ExtendWith(MockitoExtension.class)
class CostoTotalTest {

    /** Instancia de la clase bajo prueba (System Under Test). */
    private CostoTotal costoTotal;

    /** * Mock de la interfaz {@link Notificator}.
     * Se utiliza para verificar que las notificaciones se disparen sin realizar envíos reales.
     */
    @Mock
    private Notificator notificatorMock;

    /**
     * Configuración inicial antes de cada caso de prueba (Fixture).
     * Inicializa la clase {@link CostoTotal} inyectando el mock del notificador.
     */
    @BeforeEach
    void setUp() {
        costoTotal = new CostoTotal(notificatorMock);
    }

    /**
     * Grupo de pruebas enfocadas en la lógica matemática de cálculo mensual.
     */
    @Nested
    @DisplayName("Pruebas de Cálculo")
    class CalculoMensual {

        /**
         * Verifica que la suma de valores arbitrarios sea correcta.
         * Valida además que el sistema intente enviar una notificación al finalizar el cálculo.
         */
        @Test
        @DisplayName("Cálculo con valores manuales")
        void testCostoMensual() {
            assertEquals(48000, costoTotal.costoTotal(30000, 9000, 9000));
            // Verificamos interacción con el Mock
            verify(notificatorMock).enviarNotificacion(anyString());
        }

        /**
         * Valida la integración entre los objetos de servicio predefinidos y la calculadora.
         * Utiliza los costos base de {@link Television}, {@link Internet} y {@link Telefonia}.
         */
        @Test
        @DisplayName("Cálculo con costos por defecto de servicios")
        void testCostoDefault() {
            Television television = new Television();
            Internet internet = new Internet();
            Telefonia telefono = new Telefonia();

            int resultado = costoTotal.costoTotal(
                    television.getCosto(),
                    internet.getCosto(),
                    telefono.getCosto()
            );

            assertEquals(6000, resultado);
            // Verificamos interacción con el Mock
            verify(notificatorMock).enviarNotificacion(anyString());
        }
    }
}