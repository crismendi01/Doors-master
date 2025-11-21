// Handler encargado de abrir la puerta si se introduce el código correcto.
// Si el código no coincide, incrementa el contador de intentos y pasa la solicitud al siguiente handler.

public class Open extends CodeHandler {

    // Código necesario para abrir la puerta
    private String codeOpen;

    // Constructor: recibe el código de apertura y el siguiente handler de la cadena
    public Open(String code, CodeHandler nextHandler) {
        super(nextHandler);
        codeOpen = code;
    }

    // Sobrescribe el método handleCode para definir la lógica de apertura
    @Override
    public void handleCode(String code, Door door) {
        System.out.println("handle Open");

        // Si la puerta no está bloqueada, puede intentar abrirse
        if (!door.isLocked()) {

            // Si el código introducido coincide con el de apertura
            if (codeOpen.equals(code)) {
                // Resetea los intentos y abre la puerta
                door.resetState();
                door.open();

            } else {
                // Si no coincide, aumenta el número de intentos
                door.incrementNumTrials();
                System.out.println(door.getNumTrials() + " intento(s) fallido(s)");

                // Pasa el código al siguiente handler de la cadena
                super.handleCode(code, door);
            }

        } else {
            // Si la puerta está bloqueada, no puede abrirse hasta ser desbloqueada
            System.out.println("door " + door.getId() + " está bloqueada, no se puede abrir");
        }
    }
}
