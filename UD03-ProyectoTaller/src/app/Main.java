package app;
import java.util.ArrayList;
import java.util.List;

import modelo.Coche;
import modelo.Taller;
//esto lo ha hecho Pepito Juanito y Jaimito
public class Main {
    public static void main(String[] args) {
        Taller taller = new Taller("Taller Nervión");
        Coche a = new Coche("1234ABC", "Seat Ibiza", 90000, 120);
        Coche b = new Coche("2345BCD", "Renault Clio", 40000, 80);
        Coche c = new Coche("3456CDE", "Dacia Duster", 150000, 300);
        taller.agregarCoche(a);
        taller.agregarCoche(b);
        taller.agregarCoche(c);
        Coche repetido = new Coche("1234abc", "Otro modelo");

        System.out.println(a == repetido); // false
        System.out.println(a.equals(repetido)); // true
        System.out.println(taller.agregarCoche(repetido)); // false
        System.out.println(taller.getNumeroCoches()); // 3
        System.out.println(taller.getCosteTotal()); // 500.0
        System.out.println(taller.getCosteMedio());
        System.out.println(taller.getCocheMasCaro());
        System.out.println(taller.buscarCoche("2345bcd"));
        System.out.println(taller.esCosteCasiCreciente()); // true
        System.out.println(taller);
        
        System.out.println("Métodos como los del examen de la unidad 2");
        taller.imprimirGraficoCostes(20);
        System.out.println(taller.getCosteTotalRecursivo()); 
        
        
        List<Integer> lista = new ArrayList<Integer>();
        lista.add(4);lista.add(44);lista.add(14);lista.add(24);
        System.out.println(lista);
        System.out.println(lista.contains(13));
        System.out.println(lista.contains(14));
        
        System.out.println("Probando el ejercicio de revisiones");
        System.out.println(taller.getCoches());
        System.out.println(taller.primeroPendienteRevision(40000, 10000));
        System.out.println(taller.primeroPendienteRevision(40000, 8000));
        
        System.out.println();
        System.out.println("Probando el ejercicio de alternatesRepairCost");
        System.out.println(taller.getCoches());
        System.out.println(taller.alternatesRepairCost(100));
        System.out.println(taller.alternatesRepairCost(200));
    }
}





