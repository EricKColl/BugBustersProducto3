package bugbusters.vista;

import bugbusters.controlador.TiendaControlador;
import bugbusters.modelo.Articulo;
import bugbusters.modelo.Cliente;
import bugbusters.modelo.Pedido;
import bugbusters.modelo.util.JPAUtil;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    public static final String RESET = "\u001B[0m";
    public static final String AZUL = "\u001B[34m";
    public static final String VERDE = "\u001B[32m";
    public static final String ROJO = "\u001B[31m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {

        configurarLogsHibernate();

        Scanner sc = new Scanner(System.in);
        TiendaControlador controlador = new TiendaControlador();

        try {
            JPAUtil.getEntityManager().close();
        } catch (Exception e) {
            System.out.println(ROJO + "❌ Error al inicializar JPA: " + e.getMessage() + RESET);
        }

        int opcion;

        try {
            do {
                mostrarTitulo();
                mostrarMenu();

                System.out.print(CYAN + "Selecciona una opción: " + RESET);
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1 -> insertarCliente(sc, controlador);
                    case 2 -> insertarArticulo(sc, controlador);
                    case 3 -> insertarPedido(sc, controlador);
                    case 4 -> mostrarClientes(controlador);
                    case 5 -> mostrarArticulos(controlador);
                    case 6 -> mostrarPedidos(controlador);
                    case 7 -> marcarPedidoEnviado(sc, controlador);
                    case 0 -> System.out.println(VERDE + "\n✔ Saliendo del sistema..." + RESET);
                    default -> System.out.println(ROJO + "❌ Opción inválida" + RESET);
                }

            } while (opcion != 0);

        } finally {
            sc.close();
            JPAUtil.cerrar();
        }
    }

    private static void configurarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.SEVERE);
        Logger.getLogger("org.jboss").setLevel(Level.SEVERE);
        Logger.getLogger("jakarta.persistence").setLevel(Level.SEVERE);
    }

    private static void mostrarTitulo() {
        System.out.println(AZUL + "\n==========================================");
        System.out.println("        🚀 BUGBUSTERS SYSTEM v1.0");
        System.out.println("==========================================" + RESET);
    }

    private static void mostrarMenu() {
        System.out.println(AMARILLO + """
                ╔══════════════════════════════╗
                ║            MENÚ              ║
                ╠══════════════════════════════╣
                ║ 1. Añadir cliente            ║
                ║ 2. Añadir artículo           ║
                ║ 3. Añadir pedido             ║
                ║ 4. Ver clientes              ║
                ║ 5. Ver artículos             ║
                ║ 6. Ver pedidos               ║
                ║ 7. Marcar pedido enviado     ║
                ║ 0. Salir                     ║
                ╚══════════════════════════════╝
                """ + RESET);
    }

    private static void insertarCliente(Scanner sc, TiendaControlador controlador) {
        System.out.println(CYAN + "\n--- NUEVO CLIENTE ---" + RESET);

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Domicilio: ");
        String domicilio = sc.nextLine();

        System.out.print("NIF: ");
        String nif = sc.nextLine();

        System.out.print("Tipo de cliente (ESTANDAR/PREMIUM): ");
        String tipoCliente = sc.nextLine();

        boolean insertado = controlador.insertarCliente(email, nombre, domicilio, nif, tipoCliente);

        if (insertado) {
            System.out.println(VERDE + "✔ Cliente insertado correctamente\n" + RESET);
        } else {
            System.out.println(ROJO + "❌ No se ha podido insertar el cliente\n" + RESET);
        }
    }

    private static void insertarArticulo(Scanner sc, TiendaControlador controlador) {
        System.out.println(CYAN + "\n--- NUEVO ARTÍCULO ---" + RESET);

        System.out.print("Código: ");
        String codigo = sc.nextLine();

        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        System.out.print("Precio: ");
        double precio = sc.nextDouble();

        System.out.print("Gastos de envío: ");
        double envio = sc.nextDouble();

        System.out.print("Tiempo de preparación (minutos): ");
        int tiempo = sc.nextInt();
        sc.nextLine();

        boolean insertado = controlador.insertarArticulo(codigo, descripcion, precio, envio, tiempo);

        if (insertado) {
            System.out.println(VERDE + "✔ Artículo insertado correctamente\n" + RESET);
        } else {
            System.out.println(ROJO + "❌ No se ha podido insertar el artículo\n" + RESET);
        }
    }

    private static void insertarPedido(Scanner sc, TiendaControlador controlador) {

        List<Cliente> clientes = controlador.obtenerClientes();
        List<Articulo> articulos = controlador.obtenerArticulos();

        if (clientes.isEmpty() || articulos.isEmpty()) {
            System.out.println(ROJO + "❌ No hay clientes o artículos" + RESET);
            return;
        }

        System.out.println(CYAN + "\n--- SELECCIÓN CLIENTE ---" + RESET);
        clientes.forEach(c -> System.out.println(c.getIdCliente() + " | " + c.getEmail()));

        System.out.print("ID Cliente: ");
        int idCliente = sc.nextInt();

        System.out.println(CYAN + "\n--- SELECCIÓN ARTÍCULO ---" + RESET);
        articulos.forEach(a -> System.out.println(a.getIdArticulo() + " | " + a.getCodigo()));

        System.out.print("ID Artículo: ");
        int idArticulo = sc.nextInt();

        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        boolean insertado = controlador.insertarPedido(idCliente, idArticulo, cantidad);

        if (insertado) {
            System.out.println(VERDE + "✔ Pedido creado correctamente\n" + RESET);
        } else {
            System.out.println(ROJO + "❌ No se ha podido crear el pedido\n" + RESET);
        }
    }

    private static void mostrarClientes(TiendaControlador controlador) {
        List<Cliente> clientes = controlador.obtenerClientes();

        System.out.println(CYAN + "\n══════════ CLIENTES ══════════" + RESET);

        for (Cliente c : clientes) {
            System.out.println(AMARILLO + "┌──────────────────────────────┐" + RESET);
            System.out.printf(" ID cliente        : %d%n", c.getIdCliente());
            System.out.printf(" Email             : %s%n", c.getEmail());
            System.out.printf(" Nombre            : %s%n", c.getNombre());
            System.out.printf(" Domicilio         : %s%n", c.getDomicilio());
            System.out.printf(" NIF               : %s%n", c.getNif());
            System.out.printf(" Tipo de cliente   : %s%n", c.getTipoCliente());
            System.out.println(AMARILLO + "└──────────────────────────────┘" + RESET);
        }
    }

    private static void mostrarArticulos(TiendaControlador controlador) {
        List<Articulo> articulos = controlador.obtenerArticulos();

        System.out.println(CYAN + "\n══════════ ARTÍCULOS ══════════" + RESET);

        for (Articulo a : articulos) {
            System.out.println(AMARILLO + "┌──────────────────────────────┐" + RESET);
            System.out.printf(" ID artículo       : %d%n", a.getIdArticulo());
            System.out.printf(" Código            : %s%n", a.getCodigo());
            System.out.printf(" Descripción       : %s%n", a.getDescripcion());
            System.out.printf(" Precio venta (€)  : %.2f%n", a.getPrecioVenta());
            System.out.printf(" Gastos envío (€)  : %.2f%n", a.getGastosEnvio());
            System.out.printf(" Tiempo preparación: %d min%n", a.getTiempoPreparacion());
            System.out.println(AMARILLO + "└──────────────────────────────┘" + RESET);
        }
    }

    private static void mostrarPedidos(TiendaControlador controlador) {
        List<Pedido> pedidos = controlador.obtenerPedidos();

        System.out.println(CYAN + "\n══════════ PEDIDOS ══════════" + RESET);

        for (Pedido p : pedidos) {
            System.out.println(AMARILLO + "┌──────────────────────────────┐" + RESET);
            System.out.printf(" ID pedido        : %d%n", p.getIdPedido());
            System.out.printf(" Cliente          : %s%n", p.getCliente().getEmail());
            System.out.printf(" Artículo         : %s%n", p.getArticulo().getCodigo());
            System.out.printf(" Cantidad         : %d%n", p.getCantidad());
            System.out.printf(" Fecha            : %s%n", p.getFechaHora().toLocalDate());
            System.out.printf(" Hora             : %s%n", p.getFechaHora().toLocalTime().withNano(0));
            System.out.printf(" Estado           : %s%n", p.getEstado());
            System.out.println(AMARILLO + "└──────────────────────────────┘" + RESET);
        }
    }

    private static void marcarPedidoEnviado(Scanner sc, TiendaControlador controlador) {
        System.out.println(CYAN + "\n--- MARCAR PEDIDO COMO ENVIADO ---" + RESET);

        System.out.print("Introduce ID del pedido: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean actualizado = controlador.marcarPedidoEnviado(id);

        if (actualizado) {
            System.out.println(VERDE + "✔ Pedido marcado como ENVIADO\n" + RESET);
        } else {
            System.out.println(ROJO + "❌ Pedido no encontrado\n" + RESET);
        }
    }
}