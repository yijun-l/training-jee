package io.github.yijunl.webapps;

import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;
import io.github.yijunl.spec.HttpServlet;

import java.io.IOException;

public class TestServlet extends HttpServlet {
    public TestServlet() {
        super("Test Servlet");
    }

    @Override
    protected void doGet(HttpRequest req, HttpResponse resp) throws IOException {
        super.doGet(req, resp);
        String value = (String) req.getServletContext().getAttribute("web");
        System.out.println("[TestServlet] Get attribute: web = " + value);
        resp.write("<h2>Read attribute [web] = " + value + "</h2>");
    }

}
