package main;

import excepciones.StockInsuficienteException;

import java.io.Serializable;

public class Producto implements Serializable {
    private int codigo;
    private String nombre;
    private double precio;
    private int stock;
    private int idProveedor;

    public Producto(int codigo, String nombre, double precio, int stock, int idProveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.idProveedor = idProveedor;
    }

    public int getCodigo() {
        return codigo;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void aumentarStock(int cantidad) {
        stock += cantidad;
    }

    public void vender(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
        } else {
            throw new StockInsuficienteException();
        }
    }

    public String toString() {
        return nombre + " (Código: " + codigo + ", Precio: " + precio + ", Stock: " + stock + ", Proveedor ID: " + idProveedor + ")";
    }

}
