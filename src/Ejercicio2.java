import java.util.ArrayDeque;
import java.util.Deque;

public class Ejercicio2 {
    public static void main (String []args) {
        Deque<String> paginas = new ArrayDeque<>();
        System.out.println("Historial de paginas");
        paginas.push ("www.youtube.com");
        paginas.push ("www.twitch.tv");
        paginas.push ("www.netflix.com");
        for (String pagina : paginas) {
            System.out.println(pagina);
        }
        
        System.out.println("----------------------------------");

        System.out.println("Pagina Borrada");
        paginas.pop(); 
        for (String pagina : paginas) {
            System.out.println(pagina);
        }
        
        System.out.println("----------------------------------");
        System.out.println("Pagina Actual");
        System.out.println(paginas.peek());

        System.out.println("----------------------------------");
        paginas.push("www.disneyplus.com");
        for (String pagina : paginas) {
            System.out.println(pagina);
        }
        System.out.println("----------------------------------");
    }
}
