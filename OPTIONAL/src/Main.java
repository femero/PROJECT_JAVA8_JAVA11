import java.util.Optional;

public class Main {
    public static void main (String[] args) {
        DireccionDto direccionDto = new DireccionDto (Optional.ofNullable ("Hola"));
        UsuarioDto usuarioDto = new UsuarioDto (Optional.of (direccionDto));


        String direccionUsuario = usuarioDto.getDireccionDto ()
                .flatMap (DireccionDto::getDireccion)
                .orElseThrow (() -> new IllegalArgumentException ("El valor de direccion no es correcto"));

        System.out.println (direccionUsuario);
    }
}
