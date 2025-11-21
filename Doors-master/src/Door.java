import java.time.LocalDateTime;


public class Door {

    private String id;

    // Referencia al primer manejador de la cadena de responsabilidad
    private CodeHandler codeHandler;

    // Contador de intentos fallidos
    private int numTrials = 0;

    // Indica si la puerta está bloqueada
    private boolean locked = false;

    // Constructor: recibe el identificador de la puerta y el primer handler
    public Door(String ident, CodeHandler ch) {
        id = ident;
        codeHandler = ch;
    }


    public void resetState() {
        numTrials = 0;
        locked = false;
    }

    // Aumenta el número de intentos fallidos (lo usan los handlers)
    public void incrementNumTrials() {
        numTrials++;
    }

    // Devuelve el número de intentos actuales
    public int getNumTrials() {
        return numTrials;
    }

    // Indica si la puerta está bloqueada
    public boolean isLocked() {
        return locked;
    }

    // Bloquea la puerta
    public void lock() {
        locked = true;
        System.out.println("door " + id + " locked at " + LocalDateTime.now());
    }

    // Devuelve el identificador de la puerta
    public String getId() {
        return id;
    }

    // Método que abre físicamente la puerta (simulado con un print)
    public void open() {
        System.out.println("door " + id + " opened at " + LocalDateTime.now());
    }

    // Permite cambiar el comportamiento (la cadena de handlers) en tiempo de ejecución
    public void setCodeHandler(CodeHandler ch) {
        codeHandler = ch;
    }

    // Procesa un código recibido, delegando en el primer handler de la cadena
    public void processCode(String code) {
        codeHandler.handleCode(code, this);
    }
}
