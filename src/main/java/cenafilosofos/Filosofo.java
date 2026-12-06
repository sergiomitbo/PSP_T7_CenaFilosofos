package cenafilosofos;

import java.util.concurrent.Semaphore;

public class Filosofo implements Runnable {

    private int id;
    private Semaphore izquierdo;
    private Semaphore derecho;
    private Semaphore camarero;
    private int comidas = 0;

    public Filosofo(int id, Semaphore[] palillos, Semaphore camarero) {
        this.id = id;
        // Izquierda: palillo i. Derecha: palillo (i + 1) % N
        this.izquierdo = palillos[id];
        this.derecho = palillos[(id + 1) % Principal.N];
        this.camarero = camarero;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < Principal.VECES; i++) {
                pensar();
                comer();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void pensar() throws InterruptedException {
        Principal.escribir("Filósofo " + (id + 1) + " está pensando");
        Thread.sleep(500 + (int) (Math.random() * 1000));
    }

    private void comer() throws InterruptedException {
        int numIzq = id + 1;
        int numDer = (id + 1) % Principal.N + 1;

        Principal.escribir("Filósofo " + (id + 1) + " está hambriento");

        // Primero el camarero y después los dos palillos
        camarero.acquire();
        izquierdo.acquire();
        derecho.acquire();
        try {
            comidas++;
            Principal.escribir("Filósofo " + (id + 1) + " está comiendo con los palillos " + numIzq + " y " + numDer);
            Thread.sleep(500 + (int) (Math.random() * 1000));
            Principal.escribir("Filósofo " + (id + 1) + " ha terminado de comer, palillos libres: " + numIzq + ", " + numDer);
        } finally {
            // Se liberan siempre, aunque haya un error
            derecho.release();
            izquierdo.release();
            camarero.release();
        }
    }

    public int getComidas() {
        return comidas;
    }
}
