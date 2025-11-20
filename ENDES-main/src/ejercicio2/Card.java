package ejercicio2;

public class Card { // Clase que representa una carta de una baraja.

	public String suit; // Atributo que indica el palo de la carta (Espadas, Diamantes, Troboles, Corazones).
	public String value; // Atributo que indica el valor de la carta (Ace, 2, 3,...etc.)
	
	public Card (String suit, String value) { // Contruye la clase carta.
		this.suit = suit;
		this.value = value;
	}
	
	public String toString () {
		return (this.suit+"-"+this.value); // Devuelve la información de la carta como dena de texto.
	}
}
