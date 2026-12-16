package tipos;

import java.util.ArrayList;
import java.util.List;

public class Ludoteca {
	private String nombre; 
	private List<Videojuego> videojuegos;
	
	public Ludoteca(String nombre) {
		this.nombre = nombre;
		this.videojuegos = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<Videojuego> getVideojuegos() {
		return new ArrayList<>(videojuegos) ;
	}
	
//	b) Implementa buscarVideojuego: devuelve el videojuego cuyo código coincida con el 
//	recibido o null si no existe o si codigo es null. Compara los códigos con equals, no con ==. 
//	Utiliza break cuando encuentres el videojuego.
	public Videojuego buscarVideojuego(String codigo) {
		Videojuego res = null;
		if (codigo!=null) {
			for (Videojuego v : videojuegos) {
				if (v.getCodigo().equals(codigo)) {
					res=v;
					break;
				}
			}
		}
		return res;
	}
	
//	c) Implementa agregarVideojuego: devuelve false y no modifica la lista si el objeto es null o 
//	ya existe otro con el mismo código. En caso contrario, añade el objeto y devuelve true. 
//	Puedes utilizar el método del apartado anterior.
	
	//Lo suyo es hacerlo asi
	public Boolean agregarVideojuego(Videojuego videojuego) {
		Boolean res=false;
		if (videojuego!=null && buscarVideojuego(videojuego.getCodigo())==null) {
			videojuegos.add(videojuego);
			res=true;
		}
		return res;
	}
	//de esta segunda forma mola menos
//	public Boolean agregarVideojuego(Videojuego videojuego) {
//		Boolean res;
//		if (videojuego==null || buscarVideojuego(videojuego.getCodigo())!=null) {
//			res=false;
//		}
//		else {
//			videojuegos.add(videojuego);
//			res=true;
//		}
//		return res;
//	}
	
	//d) Implementa contarVideojuegos, que devuelve el número de elementos registrados. 
	public Integer contarVideojuegos() {
		return videojuegos.size();
	}
	
	//Ejercicio3
//	a) Añade a Ludoteca un método que devuelva una nueva lista con los videojuegos no 
//	completados, en el mismo orden en el que se registraron. Si no hay ninguno, devuelve una 
//	lista vacía. No modifiques la lista original.
	
	public List<Videojuego> obtenerPendientes(){
		List<Videojuego> res = new ArrayList<Videojuego>();
		for (Videojuego v : videojuegos) {
			if (!v.getCompletado()) {
				res.add(v);
			}
		}
		
		return res;
	}
	
//	b) Añade un método que devuelva el videojuego con más minutos jugados. Si hay empate, 
//	devuelve el primero registrado. Si la ludoteca está vacía, devuelve null. (RA2.d; RA4.c) 
	public Videojuego masJugado() {
		Videojuego res=null;
		for (Videojuego v : videojuegos) {
			if (res == null || v.getMinutosJugados()>res.getMinutosJugados()) {
				res=v;
			}
		}
		
		return res;
	}
	
	//EJERCICIO 4. Parejas de videojuegos (15 min) 
//	Implementa un método que cuente cuántas parejas de videojuegos distintos de la ludoteca 
//	suman exactamente objetivo minutos jugados. Cada pareja se cuenta una sola vez: si se 
//	cuenta A con B, no se puede volver a contar B con A. Un videojuego no puede formar 
//	pareja consigo mismo. Dos videojuegos distintos pueden tener los mismos minutos. Si hay 
//	menos de dos videojuegos o ninguna pareja válida, devuelve 0. El objetivo es no negativo. 
	public Integer contarParejas(Integer objetivo) {
		Integer res = 0;
		for (int i = 0; i < videojuegos.size(); i++) {
			for (int j = i+1; j < videojuegos.size(); j++) {
				Videojuego unVideoJuego = videojuegos.get(i);
				Videojuego otroVideoJuego = videojuegos.get(j);
				if (objetivo.equals(unVideoJuego.getMinutosJugados()+otroVideoJuego.getMinutosJugados())) {
					res++;
				}
			}
			
		}
		return res;
	}
	
//	EJERCICIO 5. Mayor racha creciente de tiempo de juego (20 min) 
//	Devuelve el número de videojuegos de la racha consecutiva más larga en la que los 
//	minutos jugados sean estrictamente crecientes. Una racha termina cuando el siguiente 
//	videojuego tiene los mismos minutos o menos que el anterior. No se pueden saltar 
//	videojuegos ni ordenar la lista. Si la ludoteca está vacía, devuelve 0; si tiene un único 
//	videojuego, devuelve 1. 
	public Integer mayorRachaCreciente() {

	    int longitudMayor = 0;
	    int longitudActual = 0;
	    
	    if (videojuegos.size() > 0) {

	        longitudMayor = 1;
	        longitudActual = 1;

	        for (int i = 1; i < videojuegos.size(); i++) {

	            if (videojuegos.get(i).getMinutosJugados() >
	                videojuegos.get(i - 1).getMinutosJugados()) {

	                longitudActual++;

	            } else {
	                // Se rompe la racha creciente.
	                // El videojuego actual es el primer elemento
	                // de una nueva racha, por eso empezamos en 1 y no en 0.
	                longitudActual = 1;
	            }

	            // Actualizamos la mayor racha si hemos superado la anterior.
	            if (longitudActual > longitudMayor) {
	                longitudMayor = longitudActual;
	            }
	        }
	    }

	    return longitudMayor;
	}
	
//	EJERCICIO 6. Contar videojuegos completados mediante recursividad 
//	(10 min) 
//	Devuelve el número total de videojuegos completados de la ludoteca. Resuélvelo 
//	obligatoriamente mediante recursividad, sin bucles. Crea un método auxiliar privado que 
//	reciba un único índice de la lista. Si la ludoteca está vacía, devuelve 0. Comenta el caso 
//	base y el caso recursivo. 
	public Integer contarCompletadosRecursivo() {

	    return contarCompletadosRecursivo(0);
	}

	private Integer contarCompletadosRecursivo(int i) {

	    int contador = 0;

	    // Caso base: hemos llegado al final de la lista.
	    if (i == videojuegos.size()) {
	        contador = 0;
	    } else {

	        // Caso recursivo: contamos el videojuego actual
	        // si está completado y continuamos con el siguiente.
	        if (videojuegos.get(i).getCompletado()) {
	            contador = 1 + contarCompletadosRecursivo(i + 1);
	        } else {//en este caso no sumamos pero aun asi hay q pasar al siguiente.
	            contador = contarCompletadosRecursivo(i + 1);
	        }
	    }

	    return contador;
	}
	
//	EXERCISE 7. First local maximum (10 min) 
//	In Ludoteca, write a method that returns the first video game that has strictly more playing 
//	minutes than both the previous and the next video game. The first and last games cannot be 
//	local maxima. Return null if no such game exists or if the collection contains fewer than three 
//	games. Use English names for all local variables. Stop searching as soon as you find the 
//	first local maximum. Test a case with a local maximum and a case without one in 
//	TestProyecto. 
	
	public Videojuego firstLocalMaximum() {
	    Videojuego result = null;
	    for (int i = 1; i < videojuegos.size() - 1; i++) {
	        int current = videojuegos.get(i).getMinutosJugados();
	        int previous = videojuegos.get(i - 1).getMinutosJugados();
	        int next = videojuegos.get(i + 1).getMinutosJugados();
	        if (current > previous && current > next) {
	            result = videojuegos.get(i);
	            break;
	        }
	    }
	    return result;
	}
	
}









