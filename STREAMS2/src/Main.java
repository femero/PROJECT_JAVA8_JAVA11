import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main (String[] args) {
//        Stream <String> streamDeStrings = Stream.of ("Antonio", "Maria", "Juan", "Pedro");
        List <String> lista = Arrays.asList ("Antonio", "Maria", "Juan", "Pedro");
        Stream <String> streamDeLista = lista.stream ();
/*        List <String> listaCollect = streamDeStrings.collect (Collectors.toList ());
        System.out.println (listaCollect);*/
        Stream <String> streamDeStrings = Stream.of ("Antonio", "Maria", "Juan", "Pedro")
                .filter (s -> s.contains ("a"))
                .filter (s -> s.startsWith ("M"));

        List <String> listaCollect = streamDeStrings.collect (Collectors.toList ());
        System.out.println (listaCollect);


    }
}
