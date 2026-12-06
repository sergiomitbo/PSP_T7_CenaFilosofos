package cenafilosofos;

import java.util.concurrent.Semaphore;

public class Principal {

    public static final int N = 5;
    public static final int VECES = 3;

    // Para que no se mezclen los mensajes en la consola
    private static Semaphore pantalla = new Semaphore(1, true);

    public static void main(String[] args) throws InterruptedException {

        // Un semáforo por palillo. Con true es justo (orden de llegada) y evita la inanición
        Semaphore[] palillos = new Semaphore[N];
        for (int i = 0; i < N; i++) {
            palillos[i] = new Semaphore(1, true);
        }

        // Camarero con N-1 permisos para evitar el interbloqueo
        Semaphore camarero = new Semaphore(N - 1, true);

        System.out.println("--- Empieza la cena ---");

        Filosofo[] filosofos = new Filosofo[N];
        Thread[] hilos = new Thread[N];
        for (int i = 0; i < N; i++) {
            filosofos[i] = new Filosofo(i, palillos, camarero);
            hilos[i] = new Thread(filosofos[i]);
            hilos[i].start();
        }

        for (int i = 0; i < N; i++) {
            hilos[i].join();
        }

        System.out.println("--- Fin de la cena ---");
        for (int i = 0; i < N; i++) {
            System.out.println("Filósofo " + (i + 1) + " ha comido " + filosofos[i].getComidas() + " veces");
        }
    }

    public static void escribir(String texto) {
        try {
            pantalla.acquire();
            try {
                System.out.println(texto);
            } finally {
                pantalla.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
