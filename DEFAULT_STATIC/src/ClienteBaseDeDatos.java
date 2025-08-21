public interface ClienteBaseDeDatos {

    default void conectar () {
        System.out.println ("Te has conectado a la base de datos");
    }

    static void nombreSistema () {
        System.out.println ("Nuestro systema es java");
    }

    default void desconectar () {
        System.out.println ("Estás desconectado del sistema externo");
    }
}
