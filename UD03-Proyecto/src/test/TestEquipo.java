package test;

import tipos.Jugador;
import tipos.Posicion;

public class TestEquipo {

	public static void main(String[] args) {
		Jugador j1 = new Jugador("22222222J", "Pepe", Posicion.DELANTERO);
		Jugador j2 = new Jugador("44444444X", "Juan", Posicion.DEFENSA);
		Jugador j3 = new Jugador("22222222J", "Pepe", Posicion.DELANTERO);
		if (j1.equals(j3)) {
			System.out.println("Son iguales");
		} else {
			System.out.println("Son distintos");
		}

	}

}
