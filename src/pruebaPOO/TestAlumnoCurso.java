package pruebaPOO;

public class TestAlumnoCurso {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Curso DAM3 = new Curso(1111,"desarrollo de aplicaciones multiplataforma",true);
		System.out.println(DAM3);
		
		Alumno Al1 = new Alumno(1111,"11111111R","Pepe","Gonzalez",00.0,true,DAM3);
	}
	

}
