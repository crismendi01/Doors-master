import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Clase principal que simula el uso de varias puertas con distintos comportamientos.
// Aquí se crean las cadenas de handlers (Chain of Responsibility) y se prueban los códigos.

public class Client {

    public static void main(String[] args) throws IOException {

        // Códigos que usaremos para probar
        String openCode = "1111";
        String fireAlarmCode = "2222";
        String unlockCode = "3333";

        // ==============================
        // 1️⃣ Cadena completa (door1)
        // ==============================
        // Orden de responsabilidad:
        // Log → Unlock → FireAlarm → Open → Lock
        // Esta puerta puede abrirse, activar la alarma, bloquearse tras 3 intentos
        // y desbloquearse con el código correcto.
        CodeHandler chain1 =
                new Log(new Unlock(unlockCode,
                        new FireAlarm(fireAlarmCode,
                                new Open(openCode,
                                        new Lock(null)))));

        Door d1 = new Door("d1", chain1);

        // Simulación de pruebas automáticas
        System.out.println("\n=== PRUEBA DE PUERTA d1 ===");
        d1.processCode("1111"); // código correcto → abre
        d1.processCode("2222"); // código de alarma → abre y lanza alarma
        d1.processCode("1234"); // 1er intento fallido
        d1.processCode("4321"); // 2º intento fallido
        d1.processCode("5555"); // 3er intento fallido → se bloquea
        d1.processCode("1111"); // no se puede abrir (bloqueada)
        d1.processCode("3333"); // código de desbloqueo → se desbloquea
        d1.processCode("1111"); // vuelve a abrir

        // ==============================
        // 2️⃣ Cadena simple (door2)
        // ==============================
        // Log → Open
        // Esta puerta solo registra y abre (no se bloquea ni tiene alarma)
        CodeHandler chain2 = new Log(new Open(openCode, null));
        Door d2 = new Door("d2", chain2);

        System.out.println("\n=== PRUEBA DE PUERTA d2 ===");
        d2.processCode("1111"); // abre
        d2.processCode("9999"); // fallo, pero sin bloqueo

        // ==============================
        // 3️⃣ Cadena con alarma (door3)
        // ==============================
        // Log → FireAlarm → Open
        // Esta puerta abre y tiene alarma, pero no se bloquea
        CodeHandler chain3 =
                new Log(new FireAlarm(fireAlarmCode,
                        new Open(openCode, null)));

        Door d3 = new Door("d3", chain3);

        System.out.println("\n=== PRUEBA DE PUERTA d3 ===");
        d3.processCode("2222"); // activa alarma y abre
        d3.processCode("1111"); // abre normalmente
        d3.processCode("9999"); // sin bloqueo, solo log

    }
}
