package fr.uga.iut2.genevent.util;

/**
 * Une simple StopWatch utile pour mesurer le temps d'exécution d'une méthode
 */
public class StopWatch {
    private long startTime;
    private long stopTime;
    private boolean running;

    /**
     * Créer une StopWatch
     */
    public StopWatch() {
        reset();
    }

    /**
     * Démarre la StopWatch
     */
    public void start() {
        if (running) {
            return;
        }
        running = true;
        startTime = System.currentTimeMillis();
    }

    /**
     * Arrête la StopWatch
     */
    public void stop() {
        if (!running) {
            return;
        }
        running = false;
        stopTime = System.currentTimeMillis();
    }

    /**
     * Réinitialise la StopWatch et l'arrête.
     */
    public void reset() {
        startTime = 0;
        stopTime = 0;
        running = false;
    }

    /**
     * Permet d'obtenir le temps écoulé depuis le démarrage de la StopWatch
     *
     * @return temps écoulé
     */
    public long getTime() {
        if (running) {
            return System.currentTimeMillis() - startTime;
        } else {
            return stopTime - startTime;
        }
    }

    /**
     * Permet de savoir si la StopWatch est en cours d'exécution
     *
     * @return true si la StopWatch est en cours d'exécution, false sinon
     */
    public boolean isRunning() {
        return running;
    }
}
