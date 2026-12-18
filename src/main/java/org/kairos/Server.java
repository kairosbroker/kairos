package org.kairos;

import org.kairos.dashboard.Dashboard;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private ExecutorService pool;
    private final ArgParser args;
    private final TopicManager topicManager = TopicManager.getInstance();

    public Server(ArgParser args) {
        this.args = args;
        this.pool = Executors.newFixedThreadPool(args.getMaxThreads());
    }

    public void run() throws IOException {
        ServerSocket ss = new ServerSocket(args.getPort());
        Dashboard dash = new Dashboard();
        dash.start();

        try {
            while (true) {
                Socket socket = ss.accept();
                ClientHandler ch = new ClientHandler(socket);
                pool.execute(ch);
                Logger.info("New client " + socket + " connected.");
            }
        } catch (IOException e) {
            Logger.error("Algo de errado não está certo", e);
        } finally {
            ss.close();
            pool.shutdown();
        }
    }
}
