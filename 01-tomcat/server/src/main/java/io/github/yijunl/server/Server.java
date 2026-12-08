package io.github.yijunl.server;

import io.github.yijunl.spec.Servlet;

import java.lang.reflect.Constructor;

public class Server {

    public static void main(String[] args) throws Exception {

        String targetClass = "io.github.yijunl.webapps.WebServlet";

        Class<?> clazz = Class.forName(targetClass);
        Constructor<?> constructor = clazz.getDeclaredConstructor();

        Servlet servlet = (Servlet) constructor.newInstance();
        servlet.service();

    }
}
