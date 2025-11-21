import java.time.LocalDateTime;


public class FireAlarm extends CodeHandler {

    // Código que activa la alarma de incendio
    private String codeFireAlarm;

    // Constructor: recibe el código de alarma y el siguiente handler
    public FireAlarm(String code, CodeHandler nextHandler) {
        super(nextHandler);
        codeFireAlarm = code;
    }

    @Override
    public void handleCode(String code, Door door) {
        System.out.println("handle FireAlarm");

        // Solo se puede activar si la puerta NO está bloqueada
        if (!door.isLocked()) {

            // Si el código coincide con el código de alarma
            if (codeFireAlarm.equals(code)) {
                // Se resetean los intentos fallidos
                door.resetState();

                // Se lanza la alarma (simulado con un print)
                System.out.println("ALERTA: Alarma de incendio activada en la puerta "
                        + door.getId() + " a las " + LocalDateTime.now());

                // También se abre la puerta automáticamente
                door.open();

            } else {
                // Si el código no coincide, se pasa al siguiente handler
                super.handleCode(code, door);
            }

        } else {
            // Si la puerta está bloqueada, no se puede activar la alarma desde fuera
            System.out.println("door " + door.getId() + " está bloqueada, no se puede activar la alarma");
        }
    }
}
