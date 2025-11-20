package ejercicio2;

import java.util.ArrayList;

public class DeckCards { 

	public static void main(String[] args) {

		String[] suits = { "Spades", "Diamonds", "Club", "Heart" }; // Array con los cuartro palos de la baraja.
		String[] values = { "Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King" }; // Array con los valores posibles de las cartas.

		ArrayList<Card> deck = new ArrayList<Card>(); // Lista dibde se almacenarán todas las cartas de la baraja.

		for (int i = 0; i < suits.length; i++) { // Double bucle que crea las 52 cartas (4 palos x 13 valores)
			for (int j = 0; j < values.length; j++) {
				Card card = new Card(suits[i], values[j]); // Se crea una carta utilizando un palo y un valor.
				deck.add(card); // Se añade la carta a la baraja.
			}
		}

		for (int i = 0; i < deck.size(); i++) { // Bucle para mezclar la baraja intercambio posiciones aleatoriamente
			int j = (int) Math.floor(Math.random() * i); // Número aleatorio entre 0 e i
			Card tmp = deck.get(i); // Se obtiene la carta actual para relizar el intercambio
			deck.set(i, deck.get(j)); //Se intercambian las cartas
			deck.set(j, tmp);
		}

		for (int i = 0; i < 5; i++) { // Se muestran las primeras cinco cartas de la baraja ya mezclada.
			System.out.println(deck.get(i));
		}

	}

}
