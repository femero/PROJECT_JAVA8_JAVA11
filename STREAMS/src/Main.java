import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main (String[] args) {
        Stream<String> streamDeStrings = Stream.of ("Antonio", "Maria", "Juan", "Pedro")
                .filter (s -> s.contains ("a"))
                .filter (s -> s.startsWith ("M"));
//        List <String> lista = streamDeStrings.collect (Collectors.toList ());
        System.out.println (streamDeStrings);
    }

}
