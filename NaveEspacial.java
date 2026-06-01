public class NaveEspacial extends EntidadVideojuego {
    private boolean esJugador;
    private String estadoNPC; // PATRULLAR o PERSEGUIR

    public NaveEspacial(String nombre, int x, int y, int w, int h, int vida, boolean esJugador) {
        super(nombre, x, y, w, h, vida);
        this.esJugador = esJugador;
        this.estadoNPC = esJugador ? "JUGADOR" : "PATRULLAR";
    }

    // Lógica avanzada de IA basada en la distancia al jugador
    public void pensarComportamiento(int jugadorX, int jugadorY) {
        if (esJugador) return;

        // Calculamos la distancia matemática simple (Manhattan Distance)
        int distancia = Math.abs(this.x - jugadorX) + Math.abs(this.y - jugadorY);

        // Transición de estados de la IA
        if (distancia <= 5 && estadoNPC.equals("PATRULLAR")) {
            estadoNPC = "PERSEGUIR";
            System.out.println("[IA] ¡Alerta! Enemigo '" + nombre + "' detectó al jugador. Cambiando a PERSEGUIR.");
        } else if (distancia > 5 && estadoNPC.equals("PERSEGUIR")) {
            estadoNPC = "PATRULLAR";
            System.out.println("[IA] Jugador perdido. Enemigo '" + nombre + "' regresa a PATRULLAR.");
        }
    }

    @Override
    public void actualizar() {
        if (esJugador) {
            System.out.println("[LOG] '" + nombre + "' en coordenadas (" + x + ", " + y + ")");
            return;
        }

        // Movimiento según el estado de la IA
        if (estadoNPC.equals("PERSEGUIR")) {
            this.x -= 2; // Se mueve más rápido hacia la posición del jugador
            System.out.println("[LOG] Enemigo '" + nombre + "' PERSIGUE rápido (X: " + x + ")");
        } else {
            this.x -= 1; // Movimiento de patrulla estándar
            System.out.println("[LOG] Enemigo '" + nombre + "' PATRULLA lento (X: " + x + ")");
        }
    }
    
    public boolean isEsJugador() { return esJugador; }
    public String getEstadoNPC() { return estadoNPC; }
}
