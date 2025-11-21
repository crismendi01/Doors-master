import java.time.LocalDateTime;


public class Log extends CodeHandler {

    // Constructor: recibe el siguiente handler
    public Log(CodeHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    public void handleCode(String code, Door door) {
        // Se obtiene el estado actual de la puerta (bloqueada o no)
        String estado = door.isLocked() ? "bloqueada" : "desbloqueada";

        // Se imprime la información del intento con marca de tiempo
        System.out.println("LOG [" + LocalDateTime.now() + "] -> Puerta: " + door.getId() +
                " | Estado: " + estado +
                " | Código introducido: " + code);

        // Tras registrar el intento, se pasa al siguiente handler (si existe)
        super.handleCode(code, door);
    }
}
