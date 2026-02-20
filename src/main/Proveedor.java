package main;

import java.io.Serializable;

public class Proveedor implements Serializable {
    private int id;
    private String nombre;
    private String telefono;

    private static int generadorId = 1;

    public Proveedor(int id, String nombre, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return nombre + " (ID: " + id + ", Teléfono: " + telefono + ")";
    }
}
