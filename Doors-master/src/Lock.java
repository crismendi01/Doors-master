import java.time.LocalDateTime;


public class Lock extends CodeHandler {

    // Número máximo de intentos antes de bloquear la puerta
    private static final int MAX_TRIALS = 3;

    // Constructor: solo recibe el siguiente handler, ya que no usa código propio
    public Lock(CodeHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    public void handleCode(String code, Door door) {
        System.out.println("handle Lock");

        // Si la puerta no está bloqueada, se comprueba el número de intentos
        if (!door.isLocked()) {

            // Si ya se han hecho 3 intentos fallidos, se bloquea
            if (door.getNumTrials() >= MAX_TRIALS) {
                door.lock();
                System.out.println("⚠️  Puerta " + door.getId() + " bloqueada tras " + MAX_TRIALS + " intentos fallidos a las " + LocalDateTime.now());
            } else {
                // Si no se ha alcanzado el límite, se pasa al siguiente handler
                super.handleCode(code, door);
            }

        } else {
            // Si ya está bloqueada, no hace nada más
            System.out.println("La puerta " + door.getId() + " ya está bloqueada");
        }
    }
}
