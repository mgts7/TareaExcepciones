package excepciones;

public class CodigoDuplicadoException extends RuntimeException {
    public CodigoDuplicadoException() {
        super("El objeto a crear ya existe en el sistema.");
    }
}
