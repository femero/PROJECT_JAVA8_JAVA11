public interface ClienteExterno {
    default void desconectar () {
        System.out.println ("Estás desconectado del sistema externo");
    }
}
