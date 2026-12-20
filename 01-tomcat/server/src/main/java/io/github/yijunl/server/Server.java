package io.github.yijunl.server;

import io.github.yijunl.server.connector.Connector;
import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;
import io.github.yijunl.spec.HttpServlet;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Server {

    private static final Map<String, String> urlMapping = new ConcurrentHashMap<>();
    private static final Map<String, HttpServlet> servletCache = new ConcurrentHashMap<>();
    private static final int PORT = 8999;
    private static final int THREAD_POOL_SIZE = 10;


    public static void main(String[] args) throws Exception {
        System.out.println("Server starting...");
        urlMapping.put("/web", "io.github.yijunl.webapps.WebServlet");
        urlMapping.put("/user", "io.github.yijunl.webapps.UserServlet");
        urlMapping.put("/test", "io.github.yijunl.webapps.TestServlet");

        Connector connector = new Connector(PORT, THREAD_POOL_SIZE, Server::dispatch);
        connector.start();
    }

    private static void dispatch(HttpRequest req, HttpResponse resp) throws Exception {

        String url = req.getPath();
        if (url == null){
            return;
        }

        String targetClass = urlMapping.get(url);

        if (targetClass == null) {
            resp.setStatus("404 Not Found");
            resp.write("<h1>404 Not Found</h1>");
            resp.finish();
            return;
        }

        HttpServlet servlet = servletCache.get(targetClass);

        if (servlet == null){
            System.out.println("Loading servlet: " + targetClass);
            Class<?> clazz = Class.forName(targetClass);
            servlet = (HttpServlet) clazz.getDeclaredConstructor().newInstance();
            servletCache.put(targetClass, servlet);
        }

        servlet.service(req, resp);
        resp.finish();
    }
}