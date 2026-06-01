import java.util.ArrayList;
import java.util.List;

public class MotorJuego {
    public enum EstadoJuego { MENU, JUGANDO, PAUSA, GAMEOVER }

    private EstadoJuego estadoActual;
    private List<EntidadVideojuego> entidades;

    public MotorJuego() {
        this.estadoActual = EstadoJuego.MENU;
        this.entidades = new ArrayList<>();
    }

    public void cambiarEstado(EstadoJuego nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println("[MOTOR] Estado del juego cambiado a: " + nuevoEstado);
    }

    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[MOTOR] Entidad añadida: " + entidad.getNombre());
    }

    public void actualizar() {
        if (estadoActual == EstadoJuego.JUGANDO) {
            System.out.println("\n--- [CICLO DEL JUEGO] ---");
            for (int i = 0; i < entidades.size(); i++) {
                entidades.get(i).actualizar();
            }
            verificarColisiones();
        } else {
            System.out.println("[MOTOR] El juego no está activo actualizando entidades (Estado: " + estadoActual + ")");
        }
    }

    // Detector de colisiones simple (Intersección de rectángulos 2D)
    public void verificarColisiones() {
        for (int i = 0; i < entidades.size(); i++) {
            for (int j = i + 1; j < entidades.size(); j++) {
                EntidadVideojuego e1 = entidades.get(i);
                EntidadVideojuego e2 = entidades.get(j);

                // Algoritmo matemático AABB para colisiones
                if (e1.getX() < e2.getX() + e2.getW() &&
                    e1.getX() + e1.getW() > e2.getX() &&
                    e1.getY() < e2.getY() + e2.getH() &&
                    e1.getY() + e1.getH() > e2.getY()) {
                    
                    System.out.println("[COLISIÓN] ¡" + e1.getNombre() + " ha chocado con " + e2.getNombre() + "!");
                }
            }
        }
    }

    public EstadoJuego getEstadoActual() { return estadoActual; }
}
