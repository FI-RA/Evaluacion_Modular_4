package AppEmpresa;
import java.util.ArrayList;

/**
 * Representa a un cliente del sistema de telecomunicaciones.
 * Almacena información de identidad y gestiona la lista de servicios contratados,
 * además de calcular el costo total basado en los productos activos.
 */
public class Clientes {

    /** RUT o identificador fiscal del cliente. */
    private String rut;

    /** Nombre completo del cliente. */
    private String nombre;

    /** Lista de cadenas que representan los nombres de los productos contratados. */
    private ArrayList<String> productosContratados;

    /**
     * Constructor con parámetros para inicializar un cliente con datos específicos.
     * @param nombre Nombre del cliente.
     * @param rut Identificador único (RUT).
     * @param productosContratados Lista inicial de servicios (puede ser una lista vacía).
     */
    public Clientes(String nombre, String rut, ArrayList<String> productosContratados) {
        this.nombre = nombre;
        this.rut = rut;
        this.productosContratados = productosContratados;
    }

    /**
     * Constructor por defecto.
     * Permite la creación de instancias vacías para ser configuradas mediante setters.
     */
    public Clientes() {}

    /** @return El RUT del cliente. */
    public String getRut() {
        return rut;
    }

    /** @param rutNuevo El nuevo RUT a asignar. */
    public void setRut(String rutNuevo) {
        this.rut = rutNuevo;
    }

    /** @return El nombre del cliente. */
    public String getNombre() {
        return nombre;
    }

    /** @param nombreNuevo El nuevo nombre a asignar. */
    public void setNombre(String nombreNuevo) {
        this.nombre = nombreNuevo;
    }

    /** @return La lista de productos contratados actualmente. */
    public ArrayList<String> getProductosContratados() {
        return productosContratados;
    }

    /**
     * Añade un nuevo servicio a la lista de productos del cliente.
     * @param productoUsuario Nombre del servicio (ej. "internet", "television").
     */
    public void setNuevoProducto(String productoUsuario) {
        this.productosContratados.add(productoUsuario);
    }

    /**
     * Calcula la sumatoria de costos mensuales de todos los servicios contratados.
     * Utiliza polimorfismo instanciando clases derivadas de {@link Servicios}
     * según el nombre del producto.
     * * @param listaProductos Lista de nombres de productos a evaluar.
     * @return El costo total acumulado como un valor entero.
     */
    public int gastoTotal(ArrayList<String> listaProductos) {
        String opciones;
        int costoTotal = 0;
        for (String producto : listaProductos) {
            opciones = producto.toLowerCase();

            switch (opciones) {
                case "telefono":
                    Servicios telefonia = new Telefonia();
                    costoTotal += telefonia.getCosto();
                    break;
                case "internet":
                    Servicios internet = new Internet();
                    costoTotal += internet.getCosto();
                    break;
                case "television":
                    Servicios television = new Television();
                    costoTotal += television.getCosto();
                    break;
                default:
                    System.out.println("Este servicio no corresponde");
                    break;
            }
        }
        return costoTotal;
    }
}

