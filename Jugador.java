/**
 * Programación Orientada a Objetos
 * Laboratorio 2 - Juego de Memoria
 * Descripción: Se crea una clase jugador que modela a un participante con nombre y puntaje acumulado.
 *  Esteban Sánchez 25213
 * Fecha de creación: 5/09/2025
 * Última modificación: 5/09/2025
 *Fuente de información y ayuda: ChatGPT (OpenAI)
    */

    public class Jugador {

    
    private String nombre;
    private int puntaje;

    
    public Jugador(String nombre) {
        setNombre(nombre); 
        this.puntaje = 0; //el puntaje inicia en 0
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            this.nombre = "Jugador";
        } else {
            this.nombre = nombre; //asigna el nombre, si es null o vacio asigna "Jugador"
        }
    }

   
    public void incrementarPuntaje() {
        this.puntaje += 1; //cada vez que se llama a este metodo el puntaje aumenta en 1
    }


    public void reiniciarPuntaje() {
        this.puntaje = 0;
    }
}