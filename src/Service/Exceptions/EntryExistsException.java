package Service.Exceptions;

public class EntryExistsException extends RuntimeException {
    public EntryExistsException(String message){
        super(message);
    }
}
