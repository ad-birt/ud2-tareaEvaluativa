package ejercicios;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EscribirObjetoAlumno { 

	public static void main(String[] args) throws IOException {
		File fichero = new File ("." + File.separator + "src" + File.separator + "ejercicios" + File.separator + "FichAlumno1.dat");
		// Condicion para saber si existe el archivo
		if (!fichero.exists()  && !fichero.isDirectory()) {
			fichero.createNewFile();
			System.out.println("El fichero se ha creado correctamente");
		}
		
		try (MiObjectOutputStream oos = new MiObjectOutputStream(new FileOutputStream(fichero,true))) {
			List<Alumno> listaAlumnos =  new ArrayList<>();
			listaAlumnos.add(new Alumno("Mikel","Bergara",LocalDate.parse("1997-08-28"), 654789562));
			listaAlumnos.add(new Alumno("Asier","Etxebarria",LocalDate.parse("1996-03-25"), 66489565));
			
			//Escribimos el listado de alumnos
			for (Alumno alumno: listaAlumnos) {
				oos.writeUnshared(alumno);
				System.out.println(alumno);
			}
		}catch (IOException ex) {
			ex.printStackTrace();
		}
	}

}

