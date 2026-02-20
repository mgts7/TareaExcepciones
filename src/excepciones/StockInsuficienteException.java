package excepciones;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException() {
        super("El poducto no tiene suficiente stock para completar la operación.");
    }
}
