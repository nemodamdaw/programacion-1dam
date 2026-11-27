package test;

import tipos.Coche;
import tipos.Estado;
import tipos.Taller;

public class TestProyecto {


	public static void main(String[] args) {
 
	    Taller t1 = new Taller("Juanito Reparaciones ");
	    Coche c1 = new Coche("12345c", "se0859d", "DACIA", "SANDERO", 150.0, Estado.MAL);
	    Coche c2 = new Coche("12346c", "se1234f", "SEAT", "IBIZA", 800.0, Estado.BIEN);
	    Coche c3 = new Coche("12347c", "se2345g", "RENAULT", "CLIO", 450.0, Estado.MAL);
	    Coche c4 = new Coche("12348c", "se3456h", "FORD", "FOCUS", 1200.0, Estado.BIEN);
	    Coche c5 = new Coche("12349c", "se4567j", "OPEL", "CORSA", 300.0, Estado.MAL);
	    Coche c6 = new Coche("12350c", "se5678k", "VOLKSWAGEN", "GOLF", 1500.0, Estado.BIEN);
	    Coche c7 = new Coche("12351c", "se6789l", "PEUGEOT", "208", 700.0, Estado.MAL);
	    Coche c8 = new Coche("12352c", "se7890m", "TOYOTA", "COROLLA", 2000.0, Estado.BIEN);
	    Coche c9 = new Coche("12353c", "se8901n", "CITROEN", "C3", 250.0, Estado.MAL);
	    Coche c10 = new Coche("12354c", "se9012p", "BMW", "SERIE 3", 2500.0, Estado.BIEN);

	    
	    t1.anadirCoche(c1);
	    t1.anadirCoche(c2);
	    t1.anadirCoche(c3);
	    t1.anadirCoche(c4);
	    t1.anadirCoche(c5);
	    t1.anadirCoche(c6);
	    t1.anadirCoche(c7);
	    t1.anadirCoche(c8);
	    t1.anadirCoche(c9);
	    t1.anadirCoche(c10);
	    
	    System.out.println(t1);
	    t1.getCoches().clear();
	    System.out.println(t1);
	    
//	    System.out.println(t1.MediaDeEstado(Estado.BIEN));
//	    
//	    System.out.println(c1.Descuento(50));
//	    
//	    System.out.println(c2.DiferenciaEntreCoche(c1));
	    
	    
	}

}
