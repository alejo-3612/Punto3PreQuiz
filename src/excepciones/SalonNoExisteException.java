package excepciones;

public class SalonNoExisteException extends ReservaException {
    public SalonNoExisteException(String message) {
        super(message);
    }
}
