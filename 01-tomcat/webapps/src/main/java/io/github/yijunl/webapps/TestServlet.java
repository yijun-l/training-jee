package io.github.yijunl.webapps;

import io.github.yijunl.spec.Servlet;

public class TestServlet implements Servlet {
    @Override
    public void service() {
        System.out.println("Test Servlet");
    }
}
