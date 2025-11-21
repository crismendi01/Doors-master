// Clase abstracta base para el patrón Chain of Responsibility.
// Define cómo se encadenan los distintos manejadores (handlers)
// que procesan los códigos introducidos en la puerta.

public abstract class CodeHandler {

    // Referencia al siguiente manejador en la cadena
    protected CodeHandler nextHandler;

    // Constructor: permite encadenar el siguiente manejador
    public CodeHandler(CodeHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // Método principal que procesa el código.
    // Si el manejador actual no lo gestiona, lo pasa al siguiente.
    public void handleCode(String code, Door door) {
        if (nextHandler != null) {
            // Pasa la solicitud al siguiente manejador de la cadena
            nextHandler.handleCode(code, door);
        } else {
            // Si no hay más manejadores, se indica el final de la cadena
            System.out.println("reached end of chain");
        }
    }
}
