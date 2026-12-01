package modelo;

import java.util.Objects;

public class Coche {
    private final String matricula;
    private String modelo;
    private int kilometros;
    private double costeReparacion;

    public Coche(String matricula, String modelo,
                 int kilometros, double costeReparacion) {
        if (matricula == null || matricula.isBlank()
                || modelo == null || modelo.isBlank()) {
            throw new IllegalArgumentException("Datos obligatorios");
        }
        this.matricula = matricula.trim().toUpperCase();
        this.modelo = modelo;
        setKilometros(kilometros);
        setCosteReparacion(costeReparacion);
    }

    public Coche(String matricula, String modelo) {
        this(matricula, modelo, 0, 0);
    }

    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public int getKilometros() { return kilometros; }
    public double getCosteReparacion() { return costeReparacion; }

    public void setKilometros(int kilometros) {
        if (kilometros < 0) {
            throw new IllegalArgumentException("Kilómetros negativos");
        }
        this.kilometros = kilometros;
    }

    public void setCosteReparacion(double costeReparacion) {
        if (costeReparacion < 0) {
            throw new IllegalArgumentException("Coste inválido");
        }
        this.costeReparacion = costeReparacion;
    }

    public double getCosteConIva() {
        return costeReparacion * 1.21;
    }

    @Override
    public String toString() {
        return matricula + " - " + modelo + " - "
            + kilometros + " km - " + costeReparacion + " €";
    }

	@Override
	public int hashCode() {
		return Objects.hash(matricula);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Coche other = (Coche) obj;
		return Objects.equals(matricula, other.matricula);
	}

   
}