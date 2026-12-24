package io.github.yijunl.server;

import io.github.yijunl.server.connector.Connector;
import io.github.yijunl.server.container.ServletContainer;

public class Server {

    private static final int PORT = 8999;
    private static final int THREAD_POOL_SIZE = 10;

    public static void main(String[] args) {
        System.out.println("Server starting...");

        ServletContainer app1 = new ServletContainer();
        app1.registerServlet("/web", "io.github.yijunl.webapps.WebServlet");
        app1.registerServlet("/user", "io.github.yijunl.webapps.UserServlet");

        ServletContainer app2 = new ServletContainer();
        app2.registerServlet("/test", "io.github.yijunl.webapps.TestServlet");


        Connector connector = new Connector(PORT, THREAD_POOL_SIZE, (req, resp)->{
            String url = req.getPath();
            if ("/test".equals(url)){
                app2.dispatch(req, resp);
            } else {
                app1.dispatch(req, resp);
            }
        });
        connector.start();
    }

}