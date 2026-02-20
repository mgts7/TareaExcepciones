package excepciones;

public class ProductoNoExisteException extends RuntimeException {
    public ProductoNoExisteException() {
        super("Producto no existe");
    }
}
