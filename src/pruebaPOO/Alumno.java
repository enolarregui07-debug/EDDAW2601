package pruebaPOO;

public class Alumno {
	private int codAlumno;
	private String dniAlumno, nombre, Apellidos;
	private double cuota;
	private boolean becado;
	private Curso cursoMatriculado;
	
	public Alumno(int codAlumno, String dniAlumno, String nombre, String apellidos, double cuota, boolean becado,
			Curso cursoMatriculado) {
		super();
		this.codAlumno = codAlumno;
		this.dniAlumno = dniAlumno;
		this.nombre = nombre;
		this.Apellidos = apellidos;
		this.cuota = cuota;
		this.becado = becado;
		this.cursoMatriculado = cursoMatriculado;
	}
	public Alumno(Curso cursoMatriculado) {
		this.codAlumno = 0;
		this.dniAlumno = "11111111R";
		this.nombre = "xxxxx";
		this.Apellidos = "xxxxxx";
		this.cuota = 00.00;
		this.becado = false;
		this.cursoMatriculado = cursoMatriculado;
	}

	public int getCodAlumno() {
		return codAlumno;
	}

	public void setCodAlumno(int codAlumno) {
		this.codAlumno = codAlumno;
	}

	public String getDniAlumno() {
		return dniAlumno;
	}

	public void setDniAlumno(String dniAlumno) {
		this.dniAlumno = dniAlumno;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return Apellidos;
	}

	public void setApellidos(String apellidos) {
		Apellidos = apellidos;
	}

	public double getCuota() {
		return cuota;
	}

	public void setCuota(double cuota) {
		this.cuota = cuota;
	}

	public boolean isBecado() {
		return becado;
	}

	public void setBecado(boolean becado) {
		this.becado = becado;
	}

	public Curso getCursoMatriculado() {
		return cursoMatriculado;
	}

	public void setCursoMatriculado(Curso cursoMatriculado) {
		this.cursoMatriculado = cursoMatriculado;
	}
	@Override
	public String toString() {
		return "Alumno [codAlumno=" + codAlumno + ", dniAlumno=" + dniAlumno + ", nombre=" + nombre + ", Apellidos="
				+ Apellidos + ", cuota=" + cuota + ", becado=" + becado + ", cursoMatriculado=" + cursoMatriculado
				+ "]";
	}
	
	
	
}
