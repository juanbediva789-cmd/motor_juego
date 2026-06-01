public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULADOR DE MOTOR DE VIDEOJUEGOS ===");
        MotorJuego motor = new MotorJuego();

        // 1. Intentar actualizar en el menú (no debería dejar)
        motor.actualizar();

        // 2. Iniciar partida
        motor.cambiarEstado(MotorJuego.EstadoJuego.JUGANDO);

        // 3. Crear jugador y un enemigo que está muy cerca (Provocará colisión)
        NaveEspacial jugador = new NaveEspacial("Nave Alpha", 10, 5, 2, 2, 100, true);
        NaveEspacial enemigo = new NaveEspacial("Caza Skrull", 11, 5, 2, 2, 40, false);

        motor.agregarEntidad(jugador);
        motor.agregarEntidad(enemigo);

        // 4. Ejecutar dos ciclos del reloj del juego
        motor.actualizar();
        motor.actualizar();
    }
}
