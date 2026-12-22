package io.github.yijunl.server;

import io.github.yijunl.server.connector.Connector;
import io.github.yijunl.server.container.ServletContainer;

public class Server {

    private static final int PORT = 8999;
    private static final int THREAD_POOL_SIZE = 10;

    public static void main(String[] args) {
        System.out.println("Server starting...");

        ServletContainer container = new ServletContainer();
        container.registerServlet("/web", "io.github.yijunl.webapps.WebServlet");
        container.registerServlet("/test", "io.github.yijunl.webapps.TestServlet");
        container.registerServlet("/user", "io.github.yijunl.webapps.UserServlet");

        Connector connector = new Connector(PORT, THREAD_POOL_SIZE, container::dispatch);
        connector.start();
    }

}