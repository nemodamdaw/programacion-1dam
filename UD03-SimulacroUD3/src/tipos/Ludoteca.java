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
	public Boolean agregarVideojuego(Videojuego videojuego) {
		Boolean res=false;
		if (videojuego!=null && buscarVideojuego(videojuego.getCodigo())==null) {
			videojuegos.add(videojuego);
			res=true;
		}
		return res;
	}
	
}









