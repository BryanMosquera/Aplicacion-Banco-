public class ClienteExisteException extends Exception{
    Cliente c;

    public ClienteExisteException(Cliente c) {
        this.c = c;
    }

    @Override
    public String toString() {
        return "El cliente esta repetido [" + c.clienteCompleto() + "] ya existe en la sucursal";
    } 
}
