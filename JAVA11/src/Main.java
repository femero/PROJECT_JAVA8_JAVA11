import java.util.stream.Collectors;

public class Main {

  /*  private static void isBlank() {
        String str1 = "     ".strip ();
        String str2 = "Hello";

        System.out.println(str1.isBlank()); // true
        System.out.println(str2.isBlank()); // false
    }

    private static void lines() {
        String multilineString = "Hello\nWorld\nJava 11";

        multilineString.lines()
                .forEach(System.out::println);

        // Convertir a lista
        var linesList = multilineString.lines()
                .collect(Collectors.toList());
        System.out.println(linesList); // [Hello, World, Java 11]
    }

    private static void stripIndent() {
        String indentedString = "     Line 1\n     Line 2\n     Line 3";
        String result = indentedString.stripIndent();
        System.out.println(result);
    }
*/

    public static void main(String[] args) {

        Outer outer = new Outer ();
        Outer.InnerClass inner = outer.new InnerClass();

        // La clase interna accede al miembro privado de la clase externa
        inner.mostrarMensaje();

        // La clase externa accede al miembro privado de la clase interna
//        outer.cambiarMensaje(inner, "Nuevo mensaje desde la clase externa");
        inner.mostrarMensajeInterno();
    }
}