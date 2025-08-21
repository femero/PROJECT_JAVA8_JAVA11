import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Main {
    public static void main (String[] args) {

        CompletableFuture <LocalDate> completableFuture1 = CompletableFuture.supplyAsync (() -> {
            try {
                // ========== INICIO MEDICIÓN DE TIEMPO ==========
                long tiempoInicio = System.currentTimeMillis();
                System.out.println("🚀 Iniciando hilo 1...");
                // ========== TU CÓDIGO EXISTENTE AQUÍ ==========
                // (Reemplaza este comentario con tu código actual)
                Thread.sleep (2000);
                // ========== FIN MEDICIÓN DE TIEMPO ==========
                long tiempoFin = System.currentTimeMillis();
                long duracion = tiempoFin - tiempoInicio;
                System.out.println("⏱️  Tiempo total de ejecución hilo 1: " + duracion + " ms");

            } catch (InterruptedException e) {
                throw new IllegalStateException (e);
            }
            return LocalDate.now ();
        });

        CompletableFuture <String> completableFuture2 = CompletableFuture.supplyAsync (() -> {
            try {
                // ========== INICIO MEDICIÓN DE TIEMPO ==========
                long tiempoInicio = System.currentTimeMillis();
                System.out.println("🚀 Iniciando hilo 2...");
                // ========== TU CÓDIGO EXISTENTE AQUÍ ==========
                // (Reemplaza este comentario con tu código actual)
                Thread.sleep (5000);
                // ========== FIN MEDICIÓN DE TIEMPO ==========
                long tiempoFin = System.currentTimeMillis();
                long duracion = tiempoFin - tiempoInicio;
                System.out.println("⏱️  Tiempo total de ejecución hilo 2: " + duracion + " ms");

            } catch (InterruptedException e) {
                throw new IllegalStateException (e);
            }
            return "✅ El hilo 2 ha terminado";
        });

        try {
            CompletableFuture <String> combinado = completableFuture1.thenCombine (completableFuture2, (resultado1, resultado2) -> {
//                throw new IllegalStateException ();
                return resultado1 + " y " + resultado2;
            });
            combinado.exceptionally (throwable -> {
                System.out.println("Ha habido un problema");
                return "Error ejecutando los hilos";
            });
            String resultado = combinado.get ();
            System.out.println(resultado);
        } catch (InterruptedException e) {
            throw new RuntimeException (e);
        } catch (ExecutionException e) {
            e.printStackTrace ();
        }

    }
}
