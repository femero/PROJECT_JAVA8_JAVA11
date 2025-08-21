public class Main {
    public static void main (String[] args) {
        Ejecutor claseAnonimaEjecutor = new Ejecutor () {

            @Override
            public String ejecutar (String parametro) {
                System.out.println ("Hola desde una " + parametro);
                return parametro.toUpperCase ();
            }
        };

        Ejecutor lambdaEjecutor = (parametro) -> {
            System.out.println ("Hola desde nuestra " + parametro);
            return parametro.toLowerCase ();
        };

        String resultadoClaseAnonima = claseAnonimaEjecutor.ejecutar ("clase anonima");
        String resultadoLambda = lambdaEjecutor.ejecutar ("lambda");
        System.out.println (resultadoClaseAnonima);
        System.out.println (resultadoLambda);

    }
}
