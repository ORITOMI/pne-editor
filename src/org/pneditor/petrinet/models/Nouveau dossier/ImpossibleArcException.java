package exception;
/**
 * An exception class that throws one when an arc can't exist
 */
public class ImpossibleArcException extends RuntimeException {
    public ImpossibleArcException(String message) {
        super(message);
    }
}
