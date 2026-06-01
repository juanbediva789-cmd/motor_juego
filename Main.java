public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULADOR DE MOTOR DE VIDEOJUEGOS ===");
        MotorJuego motor = new MotorJuego();
        GestorEntradas input = new GestorEntradas(motor);

        // Instanciamos los personajes (Jugador y un Enemigo)
        NaveEspacial jugador = new NaveEspacial("Nave Alpha", 10, 5, 2, 2, 100, true);
        NaveEspacial enemigo = new NaveEspacial("Caza Skrull", 12, 5, 2, 2, 40, false);
        
        motor.agregarEntidad(jugador);
        motor.agregarEntidad(enemigo);

        // Intentamos movernos sin iniciar (Debe ignorarlo)
        input.procesarComando("W", jugador);

        // Iniciamos la partida
        input.procesarComando("INICIAR", jugador);

        // Ciclo 1: Actualización automática del juego
        motor.actualizar();

        // Ciclo 2: El jugador presiona "S" (ABAJO) para esquivar o moverse
        input.procesarComando("S", jugador);
        motor.actualizar();
    }
}
