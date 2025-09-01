package ejercicios;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EscribirObjetoAlumno2 {

	public static void main(String[] args) throws IOException {
		File fichero = new File ("."+ File.separator + "src" + File.separator + "ejercicios" + File.separator + "FichAlumno.dat");
		if (!fichero.exists()  && !fichero.isDirectory()) {
		//if (!fichero.isFile()) {
			fichero.createNewFile();
			System.out.println("El fichero se ha creado correctamente");
			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichero))) {
				List<Alumno> listaAlumnos =  new ArrayList<>();
				listaAlumnos.add(new Alumno("Mikel","Bergara",LocalDate.parse("1997-08-28"), 654789562));
				listaAlumnos.add(new Alumno("Asier","Etxebarria",LocalDate.parse("1996-03-25"), 66489565));
				for (Alumno alumno: listaAlumnos) {
					oos.writeObject(alumno);
				}
			}catch (IOException ex) {
				ex.printStackTrace();
			}
		}
		else {
			try (ObjectOutputStream moos = new MiObjectOutputStream(new FileOutputStream(fichero,true))) {
				List<Alumno> listaAlumnos =  new ArrayList<>();
				listaAlumnos.add(new Alumno("Mikel","Bergara",LocalDate.parse("1997-08-28"), 654789562));
				listaAlumnos.add(new Alumno("Asier","Etxebarria",LocalDate.parse("1996-03-25"), 66489565));
				for (Alumno alumno: listaAlumnos) {
					moos.writeObject(alumno);
				}
			}catch (IOException ex) {
				ex.printStackTrace();
			}
		}
		
	}

}
