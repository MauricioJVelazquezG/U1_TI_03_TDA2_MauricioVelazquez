
import java.util.ArrayList;
import java.util.List;

class Alumno {
    String id;
    String nombre;
    int calificacion;

    public Alumno (String id, String nombre, int calificacion){
        this.id = id;
        this.nombre = nombre;
        this.calificacion = calificacion;
    }
}

public class Ejercicio {
    public static void main(String[] args) throws Exception {
        Alumno a1 = new Alumno("1", "Sylvanna", 90);
        Alumno a2 = new Alumno("2", "Josseph", 100);
        Alumno a3 = new Alumno("3", "Dunzz", 80);
        Alumno a4 = new Alumno("4", "Roberto", 90);
        Alumno a5 = new Alumno("5", "Avila", 40);
        Alumno a6 = new Alumno("6", "Diego", 70);

        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add (a1);
        alumnos.add (a2);
        alumnos.add (a3);
        alumnos.add (a4);
        alumnos.add (a5);
        alumnos.add (a6);

        double resultado = 0;
        System.out.println("Estos son las calificaciones de los alumnos");
        for (Alumno alumno : alumnos){
            System.out.println(alumno.calificacion);
            resultado += alumno.calificacion;
        }

        System.out.println("----------------------------------");
        double promedio = resultado/alumnos.size();
        System.out.println("El promedio es: " + promedio);
        System.out.println("----------------------------------");

        alumnos.removeIf(alumno -> alumno.calificacion < 60 );

        System.out.println("Esta es la nueva lista unicamente con alumnos aprobados");
        for (Alumno alumno : alumnos){
            System.out.println(alumno.calificacion);
        }

    }
}
