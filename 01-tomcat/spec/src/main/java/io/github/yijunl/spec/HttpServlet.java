package io.github.yijunl.spec;

import java.io.IOException;
import java.io.Writer;

public abstract class HttpServlet implements Servlet{
    private final String message;

    public HttpServlet(String message) {
        this.message = message;
    }

    public HttpServlet() {
        this.message = "Default Servlet Message";
    }

    @Override
    public void service() {
        System.out.println(message);
    }

    public void service(Writer output) throws IOException {
        output.write(message + "\n");
        output.flush();
    }

    public void service(HttpRequest req, HttpResponse resp) throws IOException{
        String method = req.getMethod();

        if ("GET".equalsIgnoreCase(method)){
            doGet(req, resp);
        } else {
            resp.setStatus("405 Method Not Allowed");
            resp.write("<h1> 405 Method Not Allowed </h1>");
        }
    }

    protected void doGet(HttpRequest req, HttpResponse resp) throws IOException{
        resp.write("<h1> Hello Tomcat! </h1>");
        resp.write("<p>" + message + "</p>");
    }
}
