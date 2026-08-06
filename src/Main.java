import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Alumno> listaAlumnos = new ArrayList<>();
        Alumno  alumno1 = new Alumno("Oscar", 70);
        Alumno  alumno2 = new Alumno("Karla", 95);
        Alumno  alumno3 = new Alumno("Iliana", 90);
        listaAlumnos.add(alumno1);
        listaAlumnos.add(alumno2);
        listaAlumnos.add(alumno3);

        System.out.println(listaAlumnos);
        System.out.println("Nombre del indice 2: " + listaAlumnos.get(2).getNombre());
    }
}
