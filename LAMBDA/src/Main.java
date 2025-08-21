import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main (String[] args) {
/*        Ejecutor claseAnonimaEjecutor = new Ejecutor () {
            @Override
            public String ejecutar (String parametro) {
                System.out.println ("Hola desde una " + parametro);
                return parametro.toUpperCase ();
            }
        };*/

        // Before Java 11
/*        Ejecutor lambdaEjecutor = (String parametro) -> {
            System.out.println ("Hola desde una " + parametro);
            return parametro.toLowerCase ();
        };*/

        // With Java 11
        Ejecutor lambdaEjecutor = (var parametro) -> {
            System.out.println ("Hola desde una " + parametro);
            return parametro.toLowerCase ();
        };

//        String resultadoClaseAnonima = claseAnonimaEjecutor.ejecutar ("clase anónima"); // Call the anonymous class executor
        String resultadoLambda = lambdaEjecutor.ejecutar ("lambda"); // Call the lambda executor
//        System.out.println (resultadoClaseAnonima);
        System.out.println (resultadoLambda);

/*        List <String> palabras = List.of("casa", "perro", "gato", "elefante");

        Map <Integer, List<String>> agrupadasPorLongitud = palabras.stream()
                .collect(Collectors.groupingBy((var palabra) -> palabra.length()));

        System.out.println(agrupadasPorLongitud);*/


    }
}