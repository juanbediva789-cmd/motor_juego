public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIMULADOR DE INTELIGENCIA ARTIFICIAL NPC ===");
        MotorJuego motor = new MotorJuego();
        GestorEntradas input = new GestorEntradas(motor);

        // El jugador empieza en X=10 y el enemigo lejos en X=18 (Distancia = 8)
        NaveEspacial jugador = new NaveEspacial("Nave Alpha", 10, 5, 2, 2, 100, true);
        NaveEspacial enemigo = new NaveEspacial("Caza Skrull", 18, 5, 2, 2, 40, false);
        
        motor.agregarEntidad(jugador);
        motor.agregarEntidad(enemigo);

        input.procesarComando("INICIAR", jugador);

        // Ciclo 1: Distancia es 8. Debería patrullar de forma normal.
        motor.actualizar(); 

        // Ciclo 2: El enemigo avanza un paso. Distancia es 7. Sigue patrullando.
        motor.actualizar(); 

        // Ciclo 3: El enemigo sigue avanzando. Distancia entra en el rango (<= 5).
        // ¡La IA debería disparar la alerta y cambiar a modo PERSEGUIR!
        motor.actualizar();
        
        // Ciclo 4: Al estar en modo perseguir, ahora se moverá el doble de rápido.
        motor.actualizar();
    }
}
