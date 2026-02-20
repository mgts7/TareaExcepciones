package excepciones;

public class ProveedorNoExisteException extends RuntimeException {
    public ProveedorNoExisteException() {
        super("Proveedor no existe");
    }
}
