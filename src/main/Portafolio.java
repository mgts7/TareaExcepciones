package main;

import excepciones.CapacidadMaximaException;
import excepciones.CodigoDuplicadoException;
import excepciones.ProveedorNoExisteException;
import excepciones.ProductoNoExisteException;

import java.io.Serializable;

public class Portafolio implements Serializable {
    private Proveedor[] proveedores;
    private Cliente[] clientes;
    private Producto[] productos;
    private int nProveedores;
    private int nClientes;
    private int nProductos;

    private int aProveedor;
    private int aCliente;
    private int aProducto;

    public Portafolio(int nProductos, int nClientes, int nProveedores) {
        this.nProductos = nProductos;
        this.nClientes = nClientes;
        this.nProveedores = nProveedores;
        proveedores = new Proveedor[nProveedores];
        clientes = new Cliente[nClientes];
        productos = new Producto[nProductos];
        int aProveedor = 0;
        int aCliente = 0;
        int aProducto = 0;
    }

    public void agregarProveedor(Proveedor p) {
        for (int i = 0; i < aProveedor; i++) {
            if (proveedores[i].getId() == p.getId()) {
                throw new CodigoDuplicadoException();
            }
        }
            if (aProveedor < nProveedores) {
                proveedores[aProveedor++] = p;
            } else {
                throw new CapacidadMaximaException("proveedores");
            }
        }

    public void agregarCliente(Cliente c) {
        for (int i = 0; i < aCliente; i++) {
            if (clientes[i].getId() == c.getId()) {
                throw new CodigoDuplicadoException();
            }
        }
        if (aCliente < nClientes) {
            clientes[aCliente++] = c;
        } else {
            throw new CapacidadMaximaException("clientes");
        }
    }

    public void agregarProducto(Producto p) {

        buscarProveedor(p.getIdProveedor());

        for (int i = 0; i < aProducto; i++) {
            if (productos[i].getCodigo() == p.getCodigo()) {
                throw new CodigoDuplicadoException();
            }
        }
        if (aProducto < nProductos) {
            productos[aProducto++] = p;
        } else {
            throw new CapacidadMaximaException("productos");
        }
    }

    public Proveedor buscarProveedor(int id) {
        for (int i = 0; i < aProveedor; i++) {
            if (proveedores[i].getId() == id) {
                return proveedores[i];
            }
        }
        throw new ProveedorNoExisteException();
    }

    public Producto buscarProducto(int id){
        for (int i = 0; i < aProducto; i++) {
            if (productos[i].getCodigo() == id) {
                return productos[i];
            }
        } throw new ProductoNoExisteException();
    }

    public void listarProveedores() {
        for (int i = 0; i < aProveedor; i++) {
            System.out.println(proveedores[i]);
        }
    }

    public void listarClientes() {
        for (int i = 0; i < aCliente; i++) {
            System.out.println(clientes[i]);
        }
    }

    public void listarProductos() {
        for (int i = 0; i < aProducto; i++) {
            System.out.println(productos[i]);
        }
    }

    public void aumentarStockProducto(int codigo, int cantidad) {
        Producto producto = buscarProducto(codigo);
        if (producto != null) {
            producto.aumentarStock(cantidad);
        } else {
            throw new ProductoNoExisteException();
        }
    }

    public void venderProducto(int codigo, int cantidad) {
        Producto producto = buscarProducto(codigo);
        if (producto != null) {
            producto.vender(cantidad);
        } else {
            throw new ProductoNoExisteException();
        }
    }

}


