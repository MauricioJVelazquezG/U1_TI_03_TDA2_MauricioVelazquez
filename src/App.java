import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
//Ctrl + espacio para ir agregando los Util desde abajo 

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("---------LISTA--------");
        //Inicializacion LISTA
        List<String> subjects = new ArrayList<>();
        //Agregar elementos a la lista
        subjects.add ("Math");
        subjects.add ("English");
        subjects.add ("Science");
        subjects.add ("History");
        //Recorrer elementos de la lista
        for (String subject : subjects){
            System.out.println(subjects);
        }
        //Obtener un elemento de la lista
        System.out.println(subjects.get(3));
        subjects.remove(3);
        System.out.println ("Lista despues de eliminar un elemento: " + subjects);
        //Quitamos de la lista
        subjects.remove ("Math");
        System.out.println("Nueva lista" + subjects);

        System.out.println("---------SET--------");
        //Inicializacion SET
        //Valores unicos, no se repite Math
        Set <String> subjectSet = new HashSet<>();
        subjectSet.add("English");
        subjectSet.add("Math");
        subjectSet.add("Science");
        subjectSet.add("Math");        
        for (String subject : subjectSet) {
            System.out.println(subject);
        }

        System.out.println("---------FILA--------");
        //Inicializacion Fila
        Queue<String> fila = new ArrayDeque<>();
        fila.offer("Cliente 1");
        fila.offer("Cliente 2");
        fila.offer("Cliente 3");
        System.out.println(fila.poll());
        //Recorrido
        for(String f: fila){
            System.out.println(f);
        }
        System.out.println("............");
        System.out.println("Atendiendo a " + fila.poll());
        fila.offer ("Nuevo Cliente");
        for (String f: fila){
            System.out.println(f);
        }

        System.out.println("---------STACK--------");
        //Inicializacion Stack (LIFO)
        //ctrl + d para duplicar
        Deque<String> libros = new ArrayDeque<>();
        libros.push ("Libro1");
        libros.push ("Libro2");
        libros.push ("Libro3");
        for (String libro : libros) {
            System.out.println(libro);
        }
        libros.pop();
        System.out.println(libros);
        System.out.println("...............");
        libros.push("Nuevo Libro");
        System.out.println(libros.pop());
        System.out.println(libros);

        System.out.println("---------MAP--------");
        //Inicializacion Map
        Map<Integer, String> agenda = new HashMap<>();
        agenda.put (1 , "777");
        agenda.put (2 , "555");
        agenda.put (1 , "888");
        //Cuando se repite, se actualiza, no se reemplaza
        for (Map.Entry<Integer,String> e : agenda.entrySet()){
            System.out.println(e.getKey() + " " + e.getValue());
        }
        agenda.remove(2);
        System.out.println(agenda);

    }
}
