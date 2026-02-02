package pruebaPOO;

import java.util.Objects;

public class Modulo {
	private int codModulo;
	private String nombreMod;
	private int horas;
	
	//CONSTRUCTORES//
	/*
	 * @param codModulo
	 * @param nombreMod
	 * @param horas
	 */
	public Modulo(int codModulo, String nombreMod, int horas) {
		super();
		this.codModulo = codModulo;
		this.nombreMod = nombreMod;
		this.horas = horas;
	}
	
	
	//GETERS Y SETTERS
	public int getCodModulo() {
		return codModulo;
	}
	public void setCodModulo(int codModulo) {
		this.codModulo = codModulo;
	}
	public String getNombreMod() {
		return nombreMod;
	}
	public void setNombreMod(String nombreMod) {
		this.nombreMod = nombreMod;
	}
	public int getHoras() {
		return horas;
	}
	public void setHoras(int horas) {
		this.horas = horas;
	}

	//TO STRING//
	@Override
	public String toString() {
		return "Modulo [codModulo=" + codModulo + ", nombreMod=" + nombreMod + ", horas=" + horas + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(codModulo, nombreMod);
	}

	//EQUALS Y HAS//
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Modulo other = (Modulo) obj;
		return codModulo == other.codModulo && Objects.equals(nombreMod, other.nombreMod);
	}
	
	
	//METODOS PROPIOS//
	public boolean subvencionable() {
		if(this.horas > 200) return true;
		else return false;
	}

}
