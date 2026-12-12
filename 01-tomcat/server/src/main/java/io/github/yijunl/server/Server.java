package io.github.yijunl.server;

import io.github.yijunl.spec.HttpServlet;

import java.util.Map;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private final static Map<String, String> urlMapping = new ConcurrentHashMap<>();
    private final static Map<String, HttpServlet> servletCache = new ConcurrentHashMap<>();
    private final static int PORT = 8999;
    private final static int threadPoolSize = 10;
    private static int threadPoolCount = 0;


    public static void main(String[] args) throws Exception {
        urlMapping.put("/web", "io.github.yijunl.webapps.WebServlet");
        urlMapping.put("/user", "io.github.yijunl.webapps.UserServlet");
        urlMapping.put("/test", "io.github.yijunl.webapps.TestServlet");

        ExecutorService threadPool = Executors.newFixedThreadPool(threadPoolSize);

        try (ServerSocket ss = new ServerSocket(PORT)) {
            while (true) {
                Socket cs = ss.accept();
                threadPoolCount++;
                threadPool.submit(() -> handleRequest(cs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void handleRequest(Socket cs) {
        try (cs;
             BufferedReader in = new BufferedReader(new InputStreamReader(cs.getInputStream()));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(cs.getOutputStream()));
        ) {
            System.out.println(cs.getInetAddress().getHostAddress() + ":" + cs.getPort() + " Connected, threadPool " + threadPoolCount + "/" + threadPoolSize);
            while (true) {
                out.write("enter url: ");
                out.flush();

                String url = in.readLine();

                if (url == null || "exit".equals(url)) {
                    threadPoolCount--;
                    System.out.println(cs.getInetAddress().getHostAddress() + ":" + cs.getPort() + " Disconnected, threadPool " + threadPoolCount + "/" + threadPoolSize);
                    out.write("Disconnect\n");
                    out.flush();
                    break;
                }

                String targetClass = urlMapping.get(url);

                if (targetClass == null) {
                    out.write("404 Not Found.\n");
                    out.flush();
                    continue;
                }

                HttpServlet servlet = servletCache.get(targetClass);

                if (servlet == null) {
                    Class<?> clazz = Class.forName(targetClass);
                    servlet = (HttpServlet) clazz.getDeclaredConstructor().newInstance();
                    out.write(targetClass + "first created\n");
                    out.flush();
                    servletCache.put(targetClass, servlet);
                }

                servlet.service(out);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}