package AppEmpresa;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Controlador de persistencia y lógica de negocio para la gestión de clientes.
 * Actúa como una base de datos en memoria utilizando un {@link HashMap} para
 * almacenar y recuperar objetos de la clase {@link Clientes} mediante un ID único.
 */
public class GestionClientes {

    /** * Almacenamiento centralizado de clientes.
     * La clave (Integer) representa el ID autoincremental del cliente.
     */
    static Map<Integer, Clientes> baseDatosClientes = new HashMap<>(10);

    /**
     * Registra un nuevo cliente en el sistema.
     * Si la base de datos está vacía, inicia la indexación; de lo contrario,
     * asigna el siguiente ID disponible basado en el tamaño actual del mapa.
     * * @param cliente Objeto {@link Clientes} con los datos del usuario a registrar.
     */
    public static void agregarCliente(Clientes cliente){
        if (baseDatosClientes.isEmpty()) {
            // Lógica inicial de inserción para el primer registro
            for (int i = 1; i > baseDatosClientes.size(); i--) {
                baseDatosClientes.put(i, cliente);
            }
        } else {
            // Generación de ID autoincremental simple
            baseDatosClientes.put(baseDatosClientes.size() + 1, cliente);
        }
    }

    /**
     * Imprime en la consola la lista de todos los clientes que han sido
     * agregados satisfactoriamente al sistema.
     */
    public static void mostrarCliente(){
        for (int i = 0; i < baseDatosClientes.size(); i++){
            System.out.println("Cliente " + (i + 1) + " " +
                    baseDatosClientes.get(i + 1).getNombre() + " fue agregado");
        }
    }

    /**
     * Recupera la instancia de un cliente específico mediante su identificador numérico.
     * * @param id El identificador único asignado al cliente durante el registro.
     * @return El objeto {@link Clientes} correspondiente, o {@code null} si el ID no existe.
     */
    public static Clientes mostrarClientesPorId(int id){
        return baseDatosClientes.get(id);
    }

    /**
     * Genera y muestra un reporte detallado en consola con el resumen de la cuenta del cliente.
     * * @param nombre Nombre del cliente a mostrar en el encabezado.
     * @param productos Lista de nombres de servicios (Television, Internet, etc.) contratados.
     * @param totalServicios Sumatoria del costo mensual de todos los servicios activos.
     */
    public static void resumenCliente(String nombre, ArrayList<String> productos, int totalServicios){
        System.out.println("--- RESUMEN DE CUENTA ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Productos: " + productos);
        System.out.println("Total servicios: " + totalServicios);
        System.out.println("-------------------------");
    }

}