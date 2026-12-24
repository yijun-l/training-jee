package io.github.yijunl.webapps;

import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;
import io.github.yijunl.spec.HttpServlet;

import java.io.IOException;

public class WebServlet extends HttpServlet {
    public WebServlet() {
        super("Web Servlet");
    }

    @Override
    protected void doGet(HttpRequest req, HttpResponse resp) throws IOException {
        super.doGet(req, resp);
        String value = "Web Servlet";
        req.getServletContext().setAttribute("web", value);
        System.out.println("[WebServlet] Set attribute: web = " + value);
        resp.write("<h2>Set attribute [web] = " + value + "</h2>");
    }
}
