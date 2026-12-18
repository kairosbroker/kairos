package org.kairos.dashboard;

public class Throughput {
    private int incoming = 0;
    private int outgoing = 0;
    private static Throughput INSTANCE;

    public static Throughput getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Throughput();
        }

        return INSTANCE;
    }

    public synchronized void incrementIncoming() {
        this.incoming++;
    }

    public synchronized void incrementOutgoing() {
        this.outgoing++;
    }

    public synchronized int getIncoming() {
        return this.incoming;
    }

    public synchronized int getOutgoing() {
        return this.outgoing;
    }

    public synchronized void reset() {
        this.incoming = 0;
        this.outgoing = 0;
    }
}
