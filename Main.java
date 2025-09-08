/**
 * Programación Orientada a Objetos
 * Laboratorio 2 - Juego de Memoria
 * Descripción: Se crea una clase main que gestiona el flujo del juego de memoria para dos jugadores.
 *  Esteban Sánchez 25213
 * Fecha de creación: 5/09/2025
 * Última modificación: 7/09/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear lista de emojis para las cartas
        List<String> simbolos = new ArrayList<>();
        simbolos.add("🤡");
        simbolos.add("👹");
        simbolos.add("👽");
        simbolos.add("👻");
        simbolos.add("🥶");
        simbolos.add("🍑");
        simbolos.add("🍆");
        simbolos.add("👑");

        System.out.println("Bienvenido al Juego de Memoria");

        // Nombres de jugadores
        System.out.print("Nombre del Jugador 1: ");
        String nombre1 = sc.nextLine();
        System.out.print("Nombre del Jugador 2: ");
        String nombre2 = sc.nextLine();

        Jugador[] jugadores = { new Jugador(nombre1), new Jugador(nombre2) };

        boolean seguirJugando = true;

        while (seguirJugando) {
        // Configurar dimensiones del tablero
            int filas = solicitarEntero(sc, "Ingrese número de filas (>=2): ", 2, Integer.MAX_VALUE); //el maximo es el valor mas grande que pueda tener un entero
            int columnas = solicitarEntero(sc, "Ingrese número de columnas (>=2): ", 2, Integer.MAX_VALUE);

            
            Controlador juego = new Controlador(jugadores, filas, columnas, simbolos);

         //si el juego no ha terminado, se sigue jugando
            while (!juego.partidaTerminada()) {
                Jugador actual = juego.getJugadorActual();
                System.out.println("\nTurno de " + actual.getNombre());

                // Mostrar tablero cada turno
                mostrarTablero(juego.getTablero());

                //aqui se leen las coordenadas de las cartas que el jugador quiere voltear
                int[] c1 = leerCoordenadas0(juego.getTablero(), sc, "Primera carta");
                int[] c2 = leerCoordenadas0(juego.getTablero(), sc, "Segunda carta");

                boolean acierto = juego.jugar(c1[0], c1[1], c2[0], c2[1]);

                // Mostrar tablero con las dos cartas reveladas
                mostrarTablero(juego.getTablero());

                if (acierto) {
                    System.out.println("¡Acertaste un par!");
                } else {
                    System.out.println("No son iguales. Turno del siguiente jugador.");
                    juego.ocultarPar(c1[0], c1[1], c2[0], c2[1]); // ocultar cartas tras mostrar
                }
            }

          
            mostrarResultadosPartida(juego);

            // Preguntar si quieren otra partida
            System.out.print("¿Desean jugar otra partida? (s/n): ");
            String respuesta = sc.next();
            seguirJugando = respuesta.equalsIgnoreCase("s");
            if (seguirJugando) sc.nextLine(); // limpiar salto de línea
        }

        System.out.println("=== Gracias por jugar ===");
        sc.close();
    }


    // se usa un try catch para asegurarse que el valor ingresado es un entero dentro del rango
    private static int solicitarEntero(Scanner sc, String prompt, int min, int max) {
    int v = min;
    boolean valido = false;
    while (!valido) { // aqui se pide filas y columnas del tablero.
        try {
            System.out.print(prompt);
            v = sc.nextInt(); //v es el valor que se ingresa
            if (v >= min && v <= max) {
                valido = true;
            } else {
                System.out.println("Valor fuera de rango. Intenta de nuevo.");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida, intenta otra vez.");
            sc.nextLine();
        }
    }
    return v;
}

    
    private static int[] leerCoordenadas0(Tablero tablero, Scanner sc, String etiqueta) {
        int[] coords = new int[2]; // se hace un array de 2 para guardar fila y columna
        boolean valido = false;

        while (!valido) { //aqui se asegura que las coordenadas sean validas de las posiciones de las cartas
            try {
                System.out.println(etiqueta + " (usa índices 0..filaMax, 0..colMax):"); 
                System.out.print("Fila (0.." + (tablero.getFilas() - 1) + "): "); //aqui se resta 1 porque las filas y columnas empiezan en 0
                int x = sc.nextInt( );
                System.out.print("Columna (0.." + (tablero.getColumnas() - 1) + "): ");
                int y = sc.nextInt();

                Carta carta = tablero.obtener(x, y); // Tablero devuelve null si es inválida
                if (carta != null && !carta.isMatched()) {
                    coords[0] = x;
                    coords[1] = y;
                    valido = true;
                } else {
                    System.out.println("Coordenada inválida o carta ya emparejada.");
                }
            } catch (Exception e) {
                System.out.println("Entrada inválida, intenta otra vez.");
                sc.nextLine();
            }
        }

        return coords;
    }

    
    private static void mostrarTablero(Tablero tablero) {
        System.out.println("\nTablero:");

        // aqui j es columnas e i es filas
        System.out.print("    ");
        for (int j = 0; j < tablero.getColumnas(); j++) { //j va de 0 a columnas-1 ya que -1 permite que termine
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < tablero.getFilas(); i++) { 
            // Encabezado de fila (0..filas-1)
            System.out.printf("%2d  ", i);

            
            for (int j = 0; j < tablero.getColumnas(); j++) { 
                Carta c = tablero.obtener(i, j); //obtiene la carta en la posicion (i,j)
                if (c.isMatched() || c.isRevealed()) { // si la carta esta emparejada o revelada se muestra su simbolo si no se muestra un signo de interrogacion
                    System.out.print(c.getSimbolo() + " ");
                } else {
                    System.out.print("❓ ");
                }
            }
            System.out.println();
        }
    }

    private static void mostrarResultadosPartida(Controlador juego) {
        System.out.println("\n Resultados de la Partida ");
        Jugador[] jugadores = juego.getJugadores(); 
        for (Jugador j : jugadores) { //se usa un for each para recorrer los jugadores y conocer sus puntajes
            System.out.println(j.getNombre() + ": " + j.getPuntaje() + " pares");
        }

        Jugador ganador = juego.getGanador();
        if (ganador == null) {
            System.out.println("La partida terminó en empate.");
        } else {
            System.out.println("Ganó " + ganador.getNombre());
        }
    }
}
