public class NaveEspacial extends EntidadVideojuego {
    private boolean esJugador;

    public NaveEspacial(String nombre, int x, int y, int w, int h, int vida, boolean esJugador) {
        super(nombre, x, y, w, h, vida);
        this.esJugador = esJugador;
    }

    @Override
    public void actualizar() {
        if (!esJugador) {
            // Comportamiento básico por defecto: los enemigos avanzan hacia la izquierda
            this.x -= 1;
            System.out.println("[LOG] Enemigo '" + nombre + "' se desplaza a la posición X: " + x);
        } else {
            System.out.println("[LOG] Nave Jugador '" + nombre + "' en (" + x + ", " + y + ") esperando órdenes.");
        }
    }
    
    public boolean isEsJugador() { return esJugador; }
}
