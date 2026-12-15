package tipos;

public class TestProyecto {

	public static void main(String[] args) {
		//Ejercicio 3c
//		c) Crea TestProyecto con main. Instancia una ludoteca y tres videojuegos: V01 (90 minutos, 
//				no completado), V02 (120 minutos, completado) y V03 (30 minutos, no completado), con 
//				títulos a tu elección. Añádelos, intenta añadir otro con código V01 y muestra el resultado. 
//				Busca V02 y un código inexistente, muestra los pendientes y el más jugado. Muestra el 
//				número de videojuegos. Prueba jugar(30) sobre V01 y muestra sus horas. Prueba equals 
//				entre dos objetos distintos con el mismo código. (RA2.b, d, f, h, i; RA4.e) 
//				Resultados esperados: el duplicado no se añade; la búsqueda inexistente devuelve null; 
//				pendientes V01 y V03; más jugado V02; Muestra que hay 3 video juegos; V01 tiene 2.0 
//				horas tras jugar; los objetos con igual código son iguales. 
		
		Videojuego v1= new Videojuego("V01", "titulo1", 90, false);
		Videojuego v2= new Videojuego("V02", "titulo2", 120, true);
		Videojuego v3= new Videojuego("V03", "titulo3", 30, false);
		
		Ludoteca lu = new Ludoteca("mi ludoteca");
		lu.agregarVideojuego(v1);
		lu.agregarVideojuego(v2);
		lu.agregarVideojuego(v3);
		
		System.out.println("Antes de añadir otro con codigo v1");
		System.out.println(lu.getVideojuegos());
		System.out.println("Despues de añadir otro con codigo v1");
		lu.agregarVideojuego(v1);
		System.out.println(lu.getVideojuegos());
		
		System.out.println("Prueba equals entre dos objetos distintos con el mismo código");
		Videojuego v4= new Videojuego("V03", "titulo4", 1230, true);
		if (v3.equals(v4)) {
			System.out.println("Son iguales");
		} else {
			System.out.println("Son distintos");
		}
	}

}
