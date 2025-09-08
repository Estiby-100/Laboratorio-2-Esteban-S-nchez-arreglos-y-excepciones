/**
 * Programación Orientada a Objetos
 * Laboratorio 2 - Juego de Memoria
 * Descripción: Se crea una clase controlador que gestiona la lógica del juego de memoria.
 *  Esteban Sánchez 25213
 * Fecha de creación: 5/09/2025
 * Última modificación: 7/09/2025
 *Fuente de información y ayuda: ChatGPT (OpenAI)
    */

import java.util.List;


public class Controlador {

    
    private Tablero tablero;
    private Jugador[] jugadores;
    private int turnoActual;      
    private boolean partidaActiva; 
 

    public Controlador(Jugador[] jugadores, int filas, int columnas, List<String> simbolosBase) {
        if (jugadores == null || jugadores.length < 2) {  //si no hay jugadores o son menos de 2 se crean 2 jugadores por defecto
            
            this.jugadores = new Jugador[]{ new Jugador("Jugador1"), new Jugador("Jugador2") };
        } else {
            this.jugadores = jugadores;
        }
        this.tablero = new Tablero(filas, columnas);
        this.tablero.inicializar(simbolosBase);
        this.turnoActual = 0;
        this.partidaActiva = true;
    }

    public boolean jugar(int x1, int y1, int x2, int y2) { 
        if (!partidaActiva) return false; //si la partida no esta activa no se puede jugar

       
        if (!esSeleccionValida(x1, y1) || !esSeleccionValida(x2, y2)) {
            return false;
        }
        if (x1 == x2 && y1 == y2) {
            return false; // misma casilla
        }

        Carta c1 = tablero.obtener(x1, y1);
        Carta c2 = tablero.obtener(x2, y2);

       
        if (c1 == null || c2 == null) return false;
        if (c1.isMatched() || c2.isMatched()) return false; //si alguna carta ya esta emparejada no se puede seleccionar

        // Revelar las cartas
        c1.revelar();
        c2.revelar();

        // Verificar si forman par
        if (c1.getSimbolo() != null && c1.getSimbolo().equals(c2.getSimbolo())) {
            // Emparejar
            c1.marcarEmparejada();
            c2.marcarEmparejada();
            jugadores[turnoActual].incrementarPuntaje();

            
            if (tablero.todasEmparejadas()) {
                partidaActiva = false; //se pone false porque ya no hay cartas que emparejar
            }
           
            return true; 
        } else {
            // No forman par: el turno pasa al siguiente jugador
            cambiarTurno();
            return false;
        }
    }

    //Oculta las cartas en las posiciones dadas si no están emparejadas. 
    public void ocultarPar(int x1, int y1, int x2, int y2) {
        Carta c1 = tablero.obtener(x1, y1);
        Carta c2 = tablero.obtener(x2, y2);
        if (c1 != null && !c1.isMatched()) c1.ocultar();
        if (c2 != null && !c2.isMatched()) c2.ocultar();
    }

    // Verifica si la selección de una carta es válida (dentro del tablero y no emparejada).
    public boolean esSeleccionValida(int x, int y) {
        if (!tablero.esPosValida(x, y)) return false;
        Carta c = tablero.obtener(x, y);
        if (c == null) return false;
        if (c.isMatched()) return false;
        return true;
    }

    // Indica si la partida ha terminado (todas las cartas emparejadas).
    public boolean partidaTerminada() {
        return !partidaActiva;
    }

    // Devuelve el jugador que tiene el turno es actual.
    public Jugador getJugadorActual() {
        return jugadores[turnoActual];
    }

    // Devuelve el jugador ganador o null si hay empate o la partida no ha terminado.
    public Jugador getGanador() {
        if (partidaActiva) return null; 
        int p0 = jugadores[0].getPuntaje();
        int p1 = jugadores[1].getPuntaje();
        if (p0 == p1) return null;
        return (p0 > p1) ? jugadores[0] : jugadores[1];
    }

    // Reinicia la partida con un nuevo tablero y resetea el turno.
    public void reiniciarPartida(int filas, int columnas, List<String> simbolosBase) {
        this.tablero = new Tablero(filas, columnas);
        this.tablero.inicializar(simbolosBase);
        // Los puntajes los decide Main (puede reiniciarlos o acumular sesión)
        this.turnoActual = 0;
        this.partidaActiva = true;
    }

    // Cambia el turno al siguiente jugador.
    private void cambiarTurno() {
        turnoActual = (turnoActual + 1) % jugadores.length; //aqui 0 es el primer jugador y 1 el segundo, se le suma 1 y por medio del residuo se asegura de encontrar el turno
    }


    public Tablero getTablero() {
        return tablero;
    }

    // Permite a Main consultar los puntajes actuales de los jugadores.
    public int[] getPuntajes() {
        int[] ps = new int[jugadores.length];
        for (int i = 0; i < jugadores.length; i++) {
            ps[i] = jugadores[i].getPuntaje();
        }
        return ps;
    }

    
    public Jugador[] getJugadores() {
        return jugadores;
    }
// Permite a Main cambiar los jugadores para una nueva partida).
    public void setJugadores(Jugador[] jugadores) {
        if (jugadores != null && jugadores.length >= 2) {
            this.jugadores = jugadores;
            this.turnoActual = 0;
        }
    }
}
