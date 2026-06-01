public class GestorEntradas {
    private MotorJuego motor;

    public GestorEntradas(MotorJuego motor) {
        this.motor = motor;
    }

    public void procesarComando(String comando, NaveEspacial jugador) {
        if (motor.getEstadoActual() != MotorJuego.EstadoJuego.JUGANDO) {
            if (comando.equalsIgnoreCase("INICIAR")) {
                motor.cambiarEstado(MotorJuego.EstadoJuego.JUGANDO);
            } else {
                System.out.println("[INPUT] Juego inactivo. Comando '" + comando + "' ignorado.");
            }
            return;
        }

        switch (comando.toUpperCase()) {
            case "W":
            case "ARRIBA":
                jugador.setY(jugador.getY() - 1);
                System.out.println("[INPUT] Comando detectado: Mover ARRIBA.");
                break;
            case "S":
            case "ABAJO":
                jugador.setY(jugador.getY() + 1);
                System.out.println("[INPUT] Comando detectado: Mover ABAJO.");
                break;
            case "PAUSA":
                motor.cambiarEstado(MotorJuego.EstadoJuego.PAUSA);
                break;
            default:
                System.out.println("[INPUT] Comando no reconocido: " + comando);
        }
    }
}