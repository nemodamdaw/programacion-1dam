package tipos;

import java.util.Objects;

public class Coche {

	private final String codigo;
	private final String matricula;
	private final String marca;
	private final String modelo;
	private Double precioEstimado;
	private Estado estado;

	public Coche(String codigo, String matriculo, String marca, String modelo, Double precioEstimado, Estado estado) {
		this.codigo = codigo;
		this.matricula = matriculo;
		this.marca = marca;
		this.modelo = modelo;
		this.precioEstimado = precioEstimado;
		this.estado = estado;
	}

	public Double getPrecioEstimado() {
		return precioEstimado;
	}

	public void setPrecioEstimado(Double precioEstimado) {
		this.precioEstimado = precioEstimado;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getMatriculo() {
		return matricula;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	@Override
	public String toString() {
		return "Coche [codigo=" + codigo + ", matriculo=" + matricula + ", marca=" + marca + ", modelo=" + modelo
				+ ", precioEstimado=" + precioEstimado + ", estado=" + estado + "]";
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

	public Double Descuento(Integer des) {

		Double res = getPrecioEstimado();

		res = res - (res * des) / 100;

		return res;

	}

	public Double DiferenciaEntreCoche(Coche c) {

		Double precioActual = getPrecioEstimado();
		Double precioComparacion = c.getPrecioEstimado();

		Double Resultado = precioActual - precioComparacion;

		return Resultado;

	}

}
