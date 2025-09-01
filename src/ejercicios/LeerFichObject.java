package ejercicios;

import java.io.*;

public class LeerFichObject {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Alumno alumno; // defino la variable persona
		File fichero = new File("."+ File.separator + "src" + File.separator + "ejercicios" + File.separator + "FichAlumno1.dat");
		ObjectInputStream dataIS = new ObjectInputStream(new FileInputStream(fichero));

		int i = 1;
		try {
			while (true) { // lectura del fichero
				alumno = (Alumno) dataIS.readObject(); // leer una Persona
				System.out.print(i + "=>");
				i++;
				System.out.printf("Nombre: %s, Apellido: %s %n", alumno.getNombre(),alumno.getApellido());
			}
		} catch (EOFException eo) {
			System.out.println("FIN DE LECTURA.");
		}
		dataIS.close(); // cerrar stream de entrada
	}
}