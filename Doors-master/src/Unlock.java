import java.time.LocalDateTime;



public class Unlock extends CodeHandler {

    // Código necesario para desbloquear la puerta
    private String codeUnlock;

    // Constructor: recibe el código de desbloqueo y el siguiente handler
    public Unlock(String code, CodeHandler nextHandler) {
        super(nextHandler);
        codeUnlock = code;
    }

    @Override
    public void handleCode(String code, Door door) {
        System.out.println("handle Unlock");

        // Si la puerta está bloqueada, comprueba el código
        if (door.isLocked()) {

            // Si el código es correcto, se desbloquea la puerta
            if (codeUnlock.equals(code)) {
                door.resetState();
                System.out.println("door " + door.getId() + " desbloqueada correctamente a las "
                        + LocalDateTime.now());
            } else {
                // Si no coincide, el intento es ignorado (no se desbloquea)
                System.out.println("Código incorrecto: la puerta " + door.getId() + " sigue bloqueada");
            }

        } else {
            // Si la puerta no está bloqueada, se pasa al siguiente handler
            super.handleCode(code, door);
        }
    }
}
