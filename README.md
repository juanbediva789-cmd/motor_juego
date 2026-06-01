# 🚀 Motor de Videojuego 2D - Consola Space Shooter

Este repositorio contiene el diseño e implementación de la lógica interna de control de un motor básico para un videojuego de naves espaciales en 2D (Space Shooter), ejecutado enteramente por consola. El proyecto ha sido desarrollado siguiendo un flujo de trabajo profesional con Git-Flow, Conventional Commits y asistencia mediante Inteligencia Artificial.

---

## 🏗️ Arquitectura del Software

El sistema respeta estrictamente la restricción máxima de clases (implementando exactamente 5 clases) para mantener un diseño orientado a objetos limpio y minimalista:

1. **`Main`**: Clase conductora del juego. Simula el bucle principal (Game Loop) y la inyección de comandos simulados.
2. **`MotorJuego`**: El cerebro del sistema. Controla la máquina de estados del juego (`MENU`, `JUGANDO`, `PAUSA`, `GAMEOVER`), gestiona la colección de entidades en memoria y ejecuta la verificación física de colisiones.
3. **`GestorEntradas`**: Encargado de procesar los comandos simulados recibidos ("INICIAR", "W", "S", "PAUSA") mapeándolos a acciones sobre las entidades.
4. **`EntidadVideojuego` (Clase Abstracta)**: Clase base que define las propiedades físicas comunes de cualquier objeto en pantalla: posición `(x, y)`, tamaño `(w, h)`, `nombre` y `vida`.
5. **`NaveEspacial`**: Extensión de `EntidadVideojuego`. Representa tanto la nave del jugador como los cazas enemigos mediante un flag booleano, conteniendo la máquina de estados de la Inteligencia Artificial.

---

## 📊 Diagramas UML

### 1. Diagrama de Clases UML
```mermaid
classDiagram
    class Main {
        +main(args: String[])
    }
    class GestorEntradas {
        -motor: MotorJuego
        +procesarComando(comando: String, jugador: NaveEspacial)
    }
    class MotorJuego {
        -estadoActual: EstadoJuego
        -entidades: List~EntidadVideojuego~
        +cambiarEstado(nuevoEstado: EstadoJuego)
        +agregarEntidad(entidad: EntidadVideojuego)
        +actualizar()
        +verificarColisiones()
        +getEstadoActual() EstadoJuego
    }
    class EntidadVideojuego {
        <<abstract>>
        #x: int
        #y: int
        #w: int
        #h: int
        #nombre: String
        #vida: int
        +actualizar()*
        +getX() int
        +getY() int
        +getW() int
        +getH() int
        +setX(x: int)
        +setY(y: int)
    }
    class NaveEspacial {
        -esJugador: boolean
        -estadoNPC: String
        +pensarComportamiento(jugadorX: int, jugadorY: int)
        +actualizar()
        +isEsJugador() boolean
    }

    Main --> GestorEntradas
    Main --> MotorJuego
    MotorJuego o-- EntidadVideojuego
    EntidadVideojuego <|-- NaveEspacial
    GestorEntradas --> MotorJuego

```

@startuml

actor Jugador

rectangle MotorJuego {
    usecase "Iniciar Partida" as UC1
    usecase "Mover Nave" as UC2
    usecase "Pausar Juego" as UC3
    usecase "Detectar Colisión" as UC4
    usecase "Calcular IA Enemigo" as UC5

    UC2 .> UC4 : <<include>>
    UC2 .> UC5 : <<include>>
}

Jugador --> UC1
Jugador --> UC2
Jugador --> UC3

@enduml

📝 Especificación de Casos de Uso
1. Caso de Uso: Iniciar Partida (CU-01)
Objetivo: Transicionar el motor del estado MENU al estado JUGANDO para habilitar de forma activa todas las funciones y acciones dentro del juego.

Actor Principal: Jugador.

Precondiciones: El sistema debe haber arrancado correctamente y estar situado en el estado inicial de MENU.

Flujo Principal: El proceso comienza en el momento en que el jugador introduce el comando "INICIAR". Acto seguido, la clase GestorEntradas se encarga de recibir y procesar la cadena de texto de la orden. Una vez validada la instrucción, el MotorJuego altera su estado interno cambiándolo al modo JUGANDO. Finalmente, el sistema imprime logs de confirmación en la consola para notificar de manera visual que la partida ha comenzado de forma oficial.

Flujo Alternativo: Si el jugador intenta introducir órdenes de movimiento o comandos de acción antes de activar el inicio del juego, el GestorEntradas interceptará la petición, ignorará por completo la acción y notificará en la consola que el comando ha sido descartado debido a que el juego se encuentra inactivo.

Postcondiciones: El motor del juego cambia su estado global de forma permanente, permitiendo que a partir de ese instante el método actualizar() empiece a procesar cíclicamente el comportamiento físico de todas las entidades en memoria.

Reglas de Negocio: El motor tiene prohibido procesar cualquier tipo de comportamiento móvil, IA o interacción física de objetos si el estado del sistema no es estrictamente JUGANDO.

2. Caso de Uso: Mover Nave y Detectar Colisión (CU-02)
Objetivo: Actualizar la posición cartesiana de la nave del jugador en base a un comando de movimiento simulado y verificar de manera inmediata si se produce un impacto en el espacio bidimensional.

Actor Principal: Jugador.

Precondiciones: El sistema debe encontrarse obligatoriamente en el estado activo de JUGANDO.

Flujo Principal: El flujo se inicia cuando el jugador envía una orden de dirección simulada (como el comando "S" para desplazarse hacia abajo). El GestorEntradas procesa el carácter y muta directamente la propiedad posicional del eje Y de la nave del jugador. Inmediatamente después, el método actualizar() del MotorJuego invoca de forma automática la rutina física de verificación. Si al evaluar las coordenadas no existe ningún tipo de solapamiento espacial entre las cajas virtuales de los objetos, las nuevas posiciones se consolidan en el motor sin incidencias.

Flujo Alternativo: Si durante la verificación matemática se descubre que el rectángulo virtual que delimita la nave del jugador intersecta espacialmente con el perímetro de un enemigo, el motor interrumpe el flujo limpio para disparar un log de alerta crítica de tipo [COLISIÓN], detallando qué elementos han colisionado para proceder con la posterior resta de salud.

Postcondiciones: Las coordenadas cartesianas de la entidad de la nave se modifican con éxito en el eje correspondiente y el bucle principal del juego continúa su ejecución hacia el siguiente ciclo de renderizado lógico.

Reglas de Negocio: La detección de colisiones se calcula de forma matemática estricta a través del algoritmo de cajas de colisión alineadas (AABB). El impacto se da por válido únicamente si coinciden en paralelo las cuatro comprobaciones de límites de los rectángulos: la posición izquierda de un objeto es menor que el límite derecho del otro, su borde derecho supera el izquierdo del rival, su techo es inferior a la base del otro y su base supera el techo del adversario.

🤖 Bitácora del Uso de Inteligencia Artificial
Herramienta utilizada y rol asignado
Se utilizó la IA de Gemini operando bajo el rol de Ingeniero de Software Senior / Arquitecto Java, asistiendo en la toma de decisiones del diseño OO, corrección del entorno Git y la optimización algorítmica.

Muestra de Prompts
Prompt de diseño base: "Actúa como un desarrollador Java Senior. Necesito que me programes la estructura base para un motor de videojuegos 2D por consola..."

Prompt de interacción: "Necesito añadir la simulación de entrada táctil obligatoria usando comandos de consola sin añadir dependencias externas pesadas, asegurando que el diseño final no supere el límite de 6 clases."

Control de Errores de la IA
Durante el inicio del desarrollo, la IA intentó plantear una jerarquía modular compleja dividiendo de forma nativa NaveJugador y NaveEnemiga como clases independientes, además de proponer interfaces como Colisionable. Esto causaba una sobre-ingeniería que vulneraba la restricción de diseño máxima de 6 clases impuesta por la especificación del examen.

Para corregirlo, se intervino indicando una restricción algorítmica explícita por prompt: condensar las subespecies dinámicas en una única clase (NaveEspacial) usando un flag booleano discriminador (esJugador). Esto permitió alcanzar las funcionalidades avanzadas de IA móvil empleando un total ajustado de tan solo 5 clases.

Reflexión Crítica
Ventajas: La IA acelera drásticamente la estructuración del código repetitivo (boilerplate code) y facilita la exportación inmediata a sintaxis complejas como los diagramas Mermaid estructurados.

Peligros: El uso ciego o sin supervisión de una IA puede derivar en un código que ignora las restricciones arquitectónicas de la entrega (alucinación de clases extras) o provocar fallas metodológicas en Git si no se audita minuciosamente cada paso.