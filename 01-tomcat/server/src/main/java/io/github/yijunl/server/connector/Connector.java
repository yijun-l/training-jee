package io.github.yijunl.server.connector;

import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Connector{

    private final int port;
    private ServerSocket ss;

    private final int threadPoolSize;
    private static int threadPoolCount = 0;
    private ExecutorService threadPool;

    private Adapter adapter;

    public Connector(int port, int threadPoolSize, Adapter adapter) {
        this.port = port;
        this.threadPoolSize = threadPoolSize;
        this.adapter = adapter;
    }

    public void start(){
        threadPool = Executors.newFixedThreadPool(threadPoolSize);
        try{
            ss = new ServerSocket(port);
            System.out.println("Connector started, listening on port " + port + " (threadPoolSize=" + threadPoolSize + ")");
            while (true) {
                Socket cs = ss.accept();
                threadPoolCount++;
                threadPool.submit(() -> processSocket(cs));
            }

        } catch (IOException e){
            e.printStackTrace();
        } finally {
            stop();
        }
    }

    public void stop(){
        if (ss != null){
            try{
                ss.close();
                System.out.println("Connector stopped, ServerSocket closed.");
            } catch (IOException e){
                e.printStackTrace();
            }
        }

        if (threadPool != null){
            threadPool.shutdownNow();
            System.out.println("Connector threadPool shut down.");
        }

    }

    private void processSocket(Socket cs) {
        try (cs;
             InputStream in = cs.getInputStream();
             OutputStream out = cs.getOutputStream()
        ) {
            System.out.println(cs.getInetAddress().getHostAddress() + ":" + cs.getPort() + " Connected, threadPool " + threadPoolCount + "/" + threadPoolSize);
            while (true) {
                HttpRequest req = HttpRequest.parse(in);
                if (req == null){
                    break;
                }
                HttpResponse resp = new HttpResponse(out);

                String url = req.getPath();
                if (url == null){
                    break;
                }
                adapter.service(req, resp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            threadPoolCount--;
            System.out.println(cs.getInetAddress().getHostAddress() + ":" + cs.getPort() + " Disconnected, threadPool " + threadPoolCount + "/" + threadPoolSize);
        }
    }
}