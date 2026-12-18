package org.kairos.dashboard;

import org.kairos.Logger;

public class Dashboard extends Thread {
    private Throughput throughput;
    private static final String CLEAR_SCREEN = "\u001B[2J";
    private static final String CURSOR_HOME = "\u001B[H";
    private static final String HIDE_CURSOR = "\u001B[?25l";
    private static final String SHOW_CURSOR = "\u001B[?25h";
    private static final int TIME_INTERVAL = 2000; // ms
    private static final String KAIROS_HEADER = "█   █  ███  ███ ████   ███   ████   \n" +
                                                "█░ █ ░█ ░░█  █░░█░░░█ █ ░░█ █ ░░░░  \n" +
                                                "███ ░ █████░ █░░████░░█░ ░█░ ███░░░ \n" +
                                                "█░░█ ░█░░░█░░█░░█░░█░ █░░ █░░ ░░█   \n" +
                                                "█░░░█ █░░░█░███░█░░░█░ ███ ░████░░  \n" +
                                                " ░░  ░ ░░  ░░░░░ ░░  ░  ░░░ ░░░░░ ░ \n" +
                                                "  ░   ░ ░   ░ ░░░ ░   ░  ░░░  ░░░░  ";
    
    public Dashboard() {
        this.throughput = Throughput.getInstance();
    }

    public void run() {
        try {
            while (!isInterrupted()) {
                int incoming = this.throughput.getIncoming();
                int outgoing = this.throughput.getOutgoing();

                IO.println(CLEAR_SCREEN);
                IO.println(CURSOR_HOME);
                IO.println(KAIROS_HEADER);
                IO.println(HIDE_CURSOR);
                IO.println();
                IO.println("Outgoing: " + outgoing + " messages in the last " + ((float) TIME_INTERVAL) / 1000 + " seconds");
                IO.println("Incoming: " + incoming + " messages in the last " + ((float) TIME_INTERVAL) / 1000 + " seconds");

                sleep(TIME_INTERVAL);
            }
        } catch (InterruptedException e) {
            Logger.warn("Kairós dashboard interrupted, stopping gracefully");
        }
    }
}
