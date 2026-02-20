package main;

import java.io.Serializable;

public class Cliente implements Serializable {
    private int id;
    private String nombre;
    private String email;

    public Cliente(String email, String nombre, int id) {
        this.email = email;
        this.nombre = nombre;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String toString() {
        return nombre + " (ID: " + id + ", Email: " + email + ")";
    }
}
