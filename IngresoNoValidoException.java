public class IngresoNoValidoException extends Exception {
    public IngresoNoValidoException(String message) {
        super(message);
    }

    @Override
    public String toString() {
        return "Error no se ha podido hacer el ingreso"+ getMessage();
    }
    
}
