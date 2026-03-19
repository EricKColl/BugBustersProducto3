package bugbusters.vista;

import bugbusters.modelo.*;
import bugbusters.modelo.dao.*;
import bugbusters.modelo.factory.DAOFactory;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    // 🎨 COLORES ANSI
    public static final String RESET = "\u001B[0m";
    public static final String AZUL = "\u001B[34m";
    public static final String VERDE = "\u001B[32m";
    public static final String ROJO = "\u001B[31m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ClienteDAO clienteDAO = DAOFactory.getClienteDAO();
        ArticuloDAO articuloDAO = DAOFactory.getArticuloDAO();
        PedidoDAO pedidoDAO = DAOFactory.getPedidoDAO();

        int opcion;

        do {
            mostrarTitulo();
            mostrarMenu();

            System.out.print(CYAN + "Selecciona una opción: " + RESET);
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1 -> insertarCliente(sc, clienteDAO);
                case 2 -> insertarArticulo(sc, articuloDAO);
                case 3 -> insertarPedido(sc, clienteDAO, articuloDAO, pedidoDAO);
                case 4 -> mostrarClientes(clienteDAO);
                case 5 -> mostrarArticulos(articuloDAO);
                case 6 -> mostrarPedidos(pedidoDAO);
                case 7 -> marcarPedidoEnviado(sc, pedidoDAO);

                case 0 -> System.out.println(VERDE + "\n✔ Saliendo del sistema..." + RESET);

                default -> System.out.println(ROJO + "❌ Opción inválida" + RESET);
            }

        } while (opcion != 0);

        sc.close();
    }

    // ================= UI =================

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

    // ================= FUNCIONES =================

    private static void insertarCliente(Scanner sc, ClienteDAO dao) {
        System.out.println(CYAN + "\n--- NUEVO CLIENTE ---" + RESET);

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Domicilio: ");
        String domicilio = sc.nextLine();

        System.out.print("NIF: ");
        String nif = sc.nextLine();

        dao.insertar(new ClienteEstandar(0, email, nombre, domicilio, nif));

        System.out.println(VERDE + "✔ Cliente insertado correctamente\n" + RESET);
    }

    private static void insertarArticulo(Scanner sc, ArticuloDAO dao) {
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

        dao.insertar(new Articulo(0, codigo, descripcion, precio, envio, tiempo));

        System.out.println(VERDE + "✔ Artículo insertado correctamente\n" + RESET);
    }

    private static void insertarPedido(Scanner sc, ClienteDAO cDAO, ArticuloDAO aDAO, PedidoDAO pDAO) {

        List<Cliente> clientes = cDAO.obtenerTodos();
        List<Articulo> articulos = aDAO.obtenerTodos();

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

        Cliente cliente = clientes.stream().filter(c -> c.getIdCliente() == idCliente).findFirst().orElse(null);
        Articulo articulo = articulos.stream().filter(a -> a.getIdArticulo() == idArticulo).findFirst().orElse(null);

        if (cliente == null || articulo == null) {
            System.out.println(ROJO + "❌ Datos incorrectos" + RESET);
            return;
        }

        pDAO.insertar(new Pedido(0, cliente, articulo, cantidad, LocalDateTime.now()));

        System.out.println(VERDE + "✔ Pedido creado correctamente\n" + RESET);
    }

    private static void mostrarClientes(ClienteDAO dao) {
        List<Cliente> clientes = dao.obtenerTodos();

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

    private static void mostrarArticulos(ArticuloDAO dao) {
        List<Articulo> articulos = dao.obtenerTodos();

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

    private static void mostrarPedidos(PedidoDAO dao) {
        List<Pedido> pedidos = dao.obtenerTodos();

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

    private static void marcarPedidoEnviado(Scanner sc, PedidoDAO dao) {

        System.out.println(CYAN + "\n--- MARCAR PEDIDO COMO ENVIADO ---" + RESET);

        System.out.print("Introduce ID del pedido: ");
        int id = sc.nextInt();
        sc.nextLine();

        Pedido pedido = dao.buscarPorId(id);

        if (pedido == null) {
            System.out.println(ROJO + "❌ Pedido no encontrado" + RESET);
            return;
        }

        pedido.setEstado("ENVIADO");
        dao.actualizar(pedido);

        System.out.println(VERDE + "✔ Pedido marcado como ENVIADO\n" + RESET);
    }
}