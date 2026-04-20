public class RetiroNoValidoException extends Exception {
    public RetiroNoValidoException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "Error: no ha podido realizarse el retiro - " + getMessage();
    }
    
}
