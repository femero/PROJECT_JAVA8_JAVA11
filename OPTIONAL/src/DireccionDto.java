import java.util.Optional;

public class DireccionDto {
    private Optional <String> direccion;

    public DireccionDto (Optional <String> direccion) {
        super ();
        this.direccion = direccion;
    }

    public Optional <String> getDireccion () {
        return direccion;
    }
}
