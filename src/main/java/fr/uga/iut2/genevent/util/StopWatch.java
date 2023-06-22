package fr.uga.iut2.genevent.util;

public class StopWatch {
    private long startTime;
    private long stopTime;
    private boolean running;

    public StopWatch() {
        reset();
    }

    public void start() {
        if (running) {
            return;
        }
        running = true;
        startTime = System.currentTimeMillis();
    }

    public void stop() {
        if (!running) {
            return;
        }
        running = false;
        stopTime = System.currentTimeMillis();
    }

    public void reset() {
        startTime = 0;
        stopTime = 0;
        running = false;
    }

    public long getTime() {
        if (running) {
            return System.currentTimeMillis() - startTime;
        } else {
            return stopTime - startTime;
        }
    }

    public boolean isRunning() {
        return running;
    }
}
