package io.github.yijunl.webapps;

import io.github.yijunl.spec.Servlet;

public class WebServlet implements Servlet {
    @Override
    public void service() {
        System.out.println("Web Servlet");
    }
}
