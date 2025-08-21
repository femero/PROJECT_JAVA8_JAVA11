public class Outer {
    private String mensajePrivado = "Mensaje privado de la clase externa";

    public class InnerClass {
        private String mensajeInterno = "Mensaje privado de la clase interna";

        public void mostrarMensaje () {
            // Acceso directo al miembro privado de la clase externa
            System.out.println (mensajePrivado);
        }

        public void mostrarMensajeInterno () {
            System.out.println (mensajeInterno);
        }
    }

    public void cambiarMensaje (InnerClass inner, String nuevoMensaje) {
        // Modificar el miembro privado de la instancia proporcionada
        inner.mensajeInterno = nuevoMensaje;
    }

}
