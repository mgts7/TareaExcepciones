package excepciones;

public class CapacidadMaximaException extends RuntimeException {
    public CapacidadMaximaException(String e) {
        super("La lista de " + e + " ya esta llena.");
    }
}
