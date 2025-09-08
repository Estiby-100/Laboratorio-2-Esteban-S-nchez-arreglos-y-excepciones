/**
 * Programación Orientada a Objetos
 * Laboratorio 2 - Juego de Memoria
 * Descripción: Se crea una clase tablero donde se representa la cuadrícula del juego como una lista dinámica de cartas.
 *              Administra dimensiones, acceso por (x,y) y creación/barajado de cartas.
 *  Esteban Sánchez 25213
 * Fecha de creación: 5/09/2025
 * Última modificación: 5/09/2025
 *Fuente de información y ayuda: ChatGPT (OpenAI)
    */

import java.util.ArrayList;
import java.util.Collections; //el collections sirve para barajar
import java.util.List;

public class Tablero {


    private final ArrayList<Carta> cartas; 
    private final int filas;
    private final int columnas;

    
    public Tablero(int filas, int columnas) {
        //si las filas o columnas son menores o iguales a 0 se asignan valores por defecto
        if (filas <= 0) filas = 2;       
        if (columnas <= 0) columnas = 2; 
        if ((filas * columnas) % 2 != 0) {
            
            columnas += 1;   //si el producto de filas y columnas es impar, se incrementa columnas para hacerlo par
        }
        this.filas = filas;
        this.columnas = columnas;
        this.cartas = new ArrayList<>(0); //inicializa la lista vacia
    }

    
    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    
    public ArrayList<Carta> getCartas() {
        return cartas;
    }

    
    public void inicializar(List<String> simbolosBase) {
        if (simbolosBase == null || simbolosBase.isEmpty()) { //si simbolos es nulo o vacio no se hace nada
            return; 
        }

        cartas.clear(); //limpia la lista de cartas antes de inicializar
        int total = filas * columnas; //total de cartas
        int paresNecesarios = total / 2; //cada par tiene 2 cartas

        
        for (int i = 0; i < paresNecesarios; i++) { //ese for rellena el tablero con pares de cartas, y el % asegura que puedes jugar aunque tu lista de símbolos sea más corta que el tablero.
            String simbolo = simbolosBase.get(i % simbolosBase.size());
            cartas.add(new Carta(simbolo));
            cartas.add(new Carta(simbolo));
        }

        barajar();
    }

  
    private void barajar() {
        Collections.shuffle(cartas);
    }

   
    private int indexDe(int x, int y) { //convierte coordenadas (x,y) a indice en la lista para que sea mas facil acceder a las cartas
        return x * columnas + y;
    }

    public boolean esPosValida(int x, int y) {
        return x >= 0 && x < filas && y >= 0 && y < columnas; //si x y y estan dentro de los limites del tablero 
    }

  
    public Carta obtener(int x, int y) {
        if (!esPosValida(x, y)) {
            return null;   //si la posicion no es valida regresa null
        }
        return cartas.get(indexDe(x, y)); //si es valida regresa la carta en esa posicion
    }

    public boolean todasEmparejadas() {
        for (Carta c : cartas) {
            if (!c.isMatched()) return false; //si la carta no esta emparejada regresa false
        }
        return true;
    }
}
