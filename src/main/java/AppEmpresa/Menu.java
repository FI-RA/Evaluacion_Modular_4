package AppEmpresa;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Clase encargada de la interfaz de usuario por consola.
 * Gestiona el flujo principal de la aplicación, permitiendo la navegación
 * entre el registro de clientes, la contratación de servicios y la consulta de datos.
 */
public class Menu {

    /**
     * Despliega el menú interactivo en la consola y procesa las entradas del usuario.
     * Utiliza un bucle {@code while} para mantener la sesión activa hasta que el
     * usuario decida salir.
     * * <p>Funcionalidades incluidas:</p>
     * <ul>
     * <li>Registro de nuevos clientes con validación de productos iniciales.</li>
     * <li>Adición de nuevos servicios a clientes existentes mediante su ID.</li>
     * <li>Visualización de resúmenes de gastos y servicios contratados.</li>
     * </ul>
     */
    public void mostrarMenu() {
        boolean salir = true;
        // Objeto Scanner para capturar la entrada del sistema
        Scanner sc = new Scanner(System.in);

        while (salir) {
            System.out.println("#######");
            System.out.println("# Indique las siguientes opciones: ");
            System.out.println("# 1. Registre un usuario: ");
            System.out.println("# 2. Agregue un servicio al cliente: ");
            System.out.println("# 3. Mostrar datos de cliente por id: ");
            System.out.println("# 4. Salir: ");

            // Nota: Se instancia un cliente base para la lógica de registro
            Clientes cliente = new Clientes("pepe", "123", new ArrayList<>());

            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    /** Lógica de registro de usuario y validación de producto */
                    System.out.println("Ingrese cliente");
                    sc.nextLine(); // Limpiar el buffer del scanner
                    String firstname = sc.nextLine();
                    System.out.println("Ingrese Rut");
                    String rut = sc.nextLine();
                    System.out.println("Ingrese un producto (Television, Internet, Telefono)");
                    String producto = sc.nextLine();

                    // Validación rigurosa de entrada para asegurar integridad en los servicios
                    if (!producto.equalsIgnoreCase("internet") &&
                            !producto.equalsIgnoreCase("telefono") &&
                            !producto.equalsIgnoreCase("television")){
                        System.out.println("Producto no valido: escriba uno de la lista");
                        break;
                    }

                    cliente.setRut(rut);
                    cliente.setNombre(firstname);
                    cliente.setNuevoProducto(producto);
                    GestionClientes.agregarCliente(cliente);
                    GestionClientes.mostrarCliente();
                    break;

                case 2:
                    /** Adición de un nuevo servicio a un cliente identificado por ID */
                    System.out.println("Agregar producto nuevo (Television, Telefono, Internet)");
                    String productoNuevo = sc.next();
                    if (!productoNuevo.equalsIgnoreCase("television") &&
                            !productoNuevo.equalsIgnoreCase("internet") &&
                            !productoNuevo.equalsIgnoreCase("telefono")){
                        System.out.println("Producto no valido: escriba uno de la lista");
                        break;
                    }

                    System.out.println("Seleccione el id del cliente");
                    int id = sc.nextInt();
                    Clientes clienteId2 = GestionClientes.mostrarClientesPorId(id);
                    if (clienteId2 != null) {
                        clienteId2.setNuevoProducto(productoNuevo);
                    }
                    break;

                case 3:
                    /** Generación de resumen y cálculo de gasto total por cliente */
                    System.out.println("Resumen cliente: indique el id");
                    int id2 = sc.nextInt();
                    Clientes clienteId = GestionClientes.mostrarClientesPorId(id2);
                    if (clienteId != null) {
                        GestionClientes.resumenCliente(clienteId.getNombre(),
                                clienteId.getProductosContratados(),
                                clienteId.gastoTotal(clienteId.getProductosContratados()));
                    }
                    break;

                case 4:
                    /** Finalización de la ejecución del menú */
                    System.out.println("Saliendo del sistema...");
                    salir = false;
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }
}

