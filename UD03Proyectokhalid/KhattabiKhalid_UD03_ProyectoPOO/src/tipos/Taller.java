package tipos;

import java.util.ArrayList;
import java.util.List;

public class Taller {

	private final String nombre;
	private List<Coche> coches;
	
	public Taller(String nombre) {
		this.nombre = nombre;
		this.coches = new ArrayList<>();
	}
	
	
	public List<Coche> getCoches() {
		//return coches;
		return new ArrayList<>(coches);
	}
	public void setCoches(List<Coche> coches) {
		this.coches = coches;
	}
	public String getNombre() {
		return nombre;
	}


	@Override
	public String toString() {
		return "Taller [nombre=" + nombre + ", coches=" + coches + "]";
	}
	
	public boolean anadirCoche(Coche cochequeseanade) {
	    if (cochequeseanade == null || coches.contains(cochequeseanade)) {
	        return false;
	    }
	    return coches.add(cochequeseanade);
	}
	
	public Integer MediaDeEstado(Estado estado) {
		
		Integer cont=0;
		
		for (Coche coche : coches) {
			
			if (coche.getEstado()==estado) {
				cont++;
			}
			
		}
		
		return cont;
		
	}
	
	
	
	
}
