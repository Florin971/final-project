package ro.curs.applestore.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
    public ResourceNotFoundException(String resource, long id) {
        super(resource + "with id-ul: " + id + " was not found.");
    }
}
