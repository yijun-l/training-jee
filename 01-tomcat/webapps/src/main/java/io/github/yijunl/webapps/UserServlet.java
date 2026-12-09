package io.github.yijunl.webapps;

import io.github.yijunl.spec.Servlet;

public class UserServlet implements Servlet {
    @Override
    public void service() {
        System.out.println("User Servlet");
    }
}
