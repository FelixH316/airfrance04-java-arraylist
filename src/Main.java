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

        // Remover a Maria
        listaAlumnos.remove(1);
        System.out.println("Alumno eliminado del indice 2. \n" + listaAlumnos);

        System.out.println(listaAlumnos);

        // Cambiamos el nombre del alumno Oscar a Juan Manuel
        listaAlumnos.get(0).setNombre("Juan Manuel");
        System.out.println("El alumno modificado cambio a: " + listaAlumnos.get(0).getNombre());

        // Sustituimos por completo al alumno Juan Manuel por José
        alumno1.setNombre("Jose");
        listaAlumnos.set(0, alumno1);
        System.out.println("El nombre del alumno 1 cambio a José");
        System.out.println("El tamaño de la lista es: " + listaAlumnos.size());
        System.out.println(listaAlumnos);

        for (int i = 0; i < listaAlumnos.size(); i++){
            System.out.println("El alumno en el indice " + i + " es: " + listaAlumnos.get(i));
        }

        for (Alumno alumnoo : listaAlumnos){
            System.out.println(" " + alumnoo.getNombre());
        }

        for (int j = 1; j <= 10; j++){
            System.out.println("Secuencia de numeros: " + j);
        }

    }
}
