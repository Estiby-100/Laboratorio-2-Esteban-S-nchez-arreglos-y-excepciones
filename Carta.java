
/**
 * Programación Orientada a Objetos
 * Laboratorio 2 - Juego de Memoria
 * Descripción: Modela una carta del tablero con su símbolo y estados de visibilidad/emparejamiento.
 *  Esteban Sánchez 25213
 * Fecha de creación: 5/09/2025
 * Última modificación: 5/09/2025
 *Fuente de información y ayuda: ChatGPT (OpenAI)
    */
public class Carta {

  
    private String simbolo;   
    private boolean revealed; 
    private boolean matched; 

    //aqui cada atributo es falso para que no se vea la carta ni este emparejada
    public Carta(String simbolo) {
        this.simbolo = simbolo;
        this.revealed = false;
        this.matched  = false;
    }

    
    public String getSimbolo() {
        return simbolo;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean value) { //aqui value sirve para cambiar el estado de revealed a true o false
        this.revealed = value;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean value) {
        this.matched = value;
    }

    
    public void revelar() {
        this.revealed = true;
    }

    public void ocultar() {
        this.revealed = false;
    }

    
    public void marcarEmparejada() {
        this.matched = true;
        this.revealed = true; 
    }
}
