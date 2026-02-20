import excepciones.*;
import main.*;

public static void main(String[] args) {

        Portafolio portafolio;

        File archivo = new File("portafolio.txt");

        if (archivo.exists() && archivo.length() > 0) {
                portafolio = PersistenciaLectura.leer("portafolio.txt");

                if (portafolio == null) {
                        portafolio = new Portafolio(10, 10, 2);
                }

                IO.println("Datos cargados automáticamente.");
        } else {
                portafolio = new Portafolio(10, 10, 2);
                IO.println("No hay datos previos. Se creó un portafolio nuevo.");
        }

        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
                IO.println("\n---- Menú ----");
                IO.println("1. Registrar nuevo proveedor");
                IO.println("2. Registrar nuevo cliente");
                IO.println("3. Registrar nuevo producto");
                IO.println("4. Listar proveedores");
                IO.println("5. Listar clientes");
                IO.println("6. Listar productos");
                IO.println("7. Buscar producto por codigo");
                IO.println("8. Aumentar stock de producto");
                IO.println("9. Vender producto");
                IO.println("10. Guardar portafolio en archivo");
                IO.println("11. Cargar portafolio desde archivo");
                IO.println("0. Salir");
                IO.print("Seleccione una opción: ");

                opcion = sc.nextInt();


                switch (opcion) {
                        case 1:
                                IO.println("Ingrese el codigo, nombre y telefono del proveedor");
                                IO.println("ID:");
                                int idProv = sc.nextInt();
                                IO.println("Nombre:");
                                sc.nextLine();
                                String nombreProv = sc.nextLine();
                                IO.println("Telefono:");
                                String telefonoProv = sc.next();

                                Proveedor nuevoProveedor = new Proveedor(idProv, nombreProv, telefonoProv);
                                try {
                                        portafolio.agregarProveedor(nuevoProveedor);
                                        IO.println("Proveedor registrado exitosamente.");
                                } catch (CapacidadMaximaException | CodigoDuplicadoException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 2:
                                IO.println("Ingrese el codigo, nombre y email del cliente");
                                IO.println("ID:");
                                int idCliente = sc.nextInt();
                                IO.println("Nombre:");
                                sc.nextLine();
                                String nombreCliente = sc.nextLine();
                                IO.println("Email:");
                                String emnailCliente = sc.next();

                                Cliente nuevoCliente = new Cliente(emnailCliente, nombreCliente, idCliente);

                                try{
                                        portafolio.agregarCliente(nuevoCliente);
                                        IO.println("Cliente registrado exitosamente.");
                                } catch (CapacidadMaximaException | CodigoDuplicadoException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 3:
                                IO.println("Ingrese el codigo, nombre, precio, stock y proveedor del producto");
                                IO.println("ID:");
                                int idProducto = sc.nextInt();
                                IO.println("Nombre:");
                                sc.nextLine();
                                String nombreProducto = sc.nextLine();
                                IO.println("Precio:");
                                double precioProducto = sc.nextDouble();
                                if (precioProducto < 0) {
                                        IO.println("Precio no puede ser negativo. Operación cancelada.");
                                        break;
                                }
                                IO.println("Stock:");
                                int stockProducto = sc.nextInt();
                                IO.println("ID Proveedor:");
                                int idProveedorProducto = sc.nextInt();

                                Producto nuevoProducto = new Producto(idProducto, nombreProducto, precioProducto, stockProducto, idProveedorProducto);

                                try{
                                        portafolio.agregarProducto(nuevoProducto);
                                        IO.println("Producto registrado exitosamente.");
                                } catch (ProveedorNoExisteException | CapacidadMaximaException | CodigoDuplicadoException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 4:
                                portafolio.listarProveedores();
                                break;
                        case 5:
                                portafolio.listarClientes();
                                break;
                        case 6:
                                portafolio.listarProductos();
                                break;
                        case 7:

                                IO.println("Ingrese el codigo del producto a buscar:");
                                int codigoBuscar = sc.nextInt();
                                try {
                                        Producto productoEncontrado = portafolio.buscarProducto(codigoBuscar);
                                        IO.println("Producto encontrado: " + productoEncontrado);
                                } catch (ProductoNoExisteException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 8:
                                IO.println("Ingrese el codigo del producto y la cantidad a aumentar:");
                                IO.println("Codigo:");
                                int codigoAumentar = sc.nextInt();
                                IO.println("Cantidad a aumentar:");
                                int cantidadAumentar = sc.nextInt();
                                try { portafolio.aumentarStockProducto(codigoAumentar, cantidadAumentar);
                                        IO.println("Stock aumentado exitosamente.");
                                } catch (ProductoNoExisteException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 9:
                                IO.println("Ingrese el codigo del producto y la cantidad a vender:");
                                IO.println("Codigo:");
                                int codigoVender = sc.nextInt();
                                IO.println("Cantidad a vender:");
                                int cantidadVender = sc.nextInt();
                                try {portafolio.venderProducto(codigoVender, cantidadVender);
                                        IO.println("Producto vendido exitosamente.");
                                } catch (ProductoNoExisteException | StockInsuficienteException e) {
                                        IO.println(e.getMessage());
                                }
                                break;
                        case 10:
                                Persistencia.guardar("portafolio.txt", portafolio);
                                break;
                        case 11:
                                portafolio = PersistenciaLectura.leer("portafolio.txt");
                                IO.println("Portafolio cargado correctamente.");
                                break;
                        case 0:
                                IO.println("Saliendo del programa...");
                                break;
                        default:
                                IO.println("Opción no válida. Intente nuevamente.");
                }
        }

}