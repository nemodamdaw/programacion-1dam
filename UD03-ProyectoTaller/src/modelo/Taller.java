package modelo;

import java.util.ArrayList;
import java.util.List;

public class Taller {
    private final String nombre;
    private final List<Coche> coches;

    public Taller(String nombre) {
        this.nombre = nombre;
        this.coches = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Coche> getCoches() {
        return new ArrayList<>(coches);
    }

    public boolean agregarCoche(Coche coche) {
        boolean agregado = false;
        if (coche != null && !coches.contains(coche)
                && buscarCoche(coche.getMatricula()) == null) {
            agregado = coches.add(coche);
        }
        return agregado;
    }

    public int getNumeroCoches() {
        return coches.size();
    }

    public double getCosteTotal() {
        double total = 0;
        for (Coche coche : coches) {
            total += coche.getCosteReparacion();
        }
        return total;
    }

    public Coche buscarCoche(String matricula) {
        Coche encontrado = null;
        String codigo = matricula.trim().toUpperCase();

        for (int i = 0; i < coches.size(); i++) {
            Coche coche = coches.get(i);
            if (coche.getMatricula().equals(codigo)) {
                encontrado = coche;
                break;
            }
        }
        return encontrado;
    }

    public boolean eliminarCoche(String matricula) {
        Coche coche = buscarCoche(matricula);
        boolean eliminado = false;
        if (coche != null) {
            eliminado = coches.remove(coche);
        }
        return eliminado;
    }

    public List<Coche> getCochesConMasKilometros(int limite) {
        List<Coche> resultado = new ArrayList<>();
        for (Coche coche : coches) {
            if (coche.getKilometros() > limite) {
                resultado.add(coche);
            }
        }
        return resultado;
    }

    public double getCosteMedio() {
        double media = 0;
        if (!coches.isEmpty()) {
            media = getCosteTotal() / getNumeroCoches();
        }
        return media;
    }

    public Coche getCocheMasCaro() {
        Coche masCaro = null;
        for (Coche coche : coches) {
            if (masCaro == null || coche.getCosteReparacion()
                    > masCaro.getCosteReparacion()) {
                masCaro = coche;
            }
        }
        return masCaro;
    }

    public double getCosteTotalConIva() {
        return getCosteTotal() * 1.21;
    }

    /*
     * UD2, ejercicio 5: solución equivalente del examen.
     * Trabajábamos directamente con números.
     *
     * public static Boolean esCasiCreciente(List<Integer> datos) {
     *     int cont= 0;
           boolean res=true;
     *     for (int i = 1; i < datos.size(); i++) {
     *         if (datos.get(i) <= datos.get(i - 1)) {
     *             cont++;
     *             if (cont > 1) {
                       res=false;
     *                 break;
     *             }
     *         }
     *     }
     *     return res;
     * }
     */

    // UD3: trabajamos con objetos Coche y sus getters.
    public boolean esCosteCasiCreciente() {
        int cont = 0;
        boolean res=true;
        for (int i = 1; i < coches.size(); i++) {
            if (coches.get(i).getCosteReparacion() <= coches.get(i - 1).getCosteReparacion()) {
                cont++;
                if (cont > 1) {
                	res=false;
                    break;
                }
            }
        }
        return res;
    }

    @Override
    public String toString() {
        StringBuilder texto = new StringBuilder(nombre);
        for (Coche coche : coches) {
            texto.append("\n").append(coche);
        }
        return texto.toString();
    }

    // TODO 1: clasificar el estado de mantenimiento.
    public String clasificarMantenimiento(String matricula) {
        throw new UnsupportedOperationException("Pendiente");
    }

    // TODO 2: imprimir el informe gráfico de reparaciones.
    public void imprimirGraficoCostes(int eurosPorAsterisco) {
        throw new UnsupportedOperationException("Pendiente");
    }

    // TODO 3: localizar el primer coche con revisión pendiente.
    public Coche primeroPendienteRevision(int intervalo, int margen) {
        throw new UnsupportedOperationException("Pendiente");
    }

    // TODO 4: calcular el presupuesto de forma recursiva.
    public double getCosteTotalRecursivo() {
        throw new UnsupportedOperationException("Pendiente");
    }

    // TODO 5: buscar un grupo consecutivo de reparaciones.
    public int primeraVentanaObjetivo(int longitud, double objetivo) {
        throw new UnsupportedOperationException("Pendiente");
    }

    // TODO 6: comprobar la alternancia de cargas de trabajo.
    public boolean alternatesRepairCost(double threshold) {
        throw new UnsupportedOperationException("Pendiente");
    }
}
