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
	
	
	
}









