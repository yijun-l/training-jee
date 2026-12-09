package io.github.yijunl.server;

import io.github.yijunl.spec.Servlet;

import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;

public class Server {

    private final static Map<String, String> urlMapping = new HashMap<>();
    private final static Map<String, Servlet> servletCache = new HashMap<>();

    public static void main(String[] args) throws Exception {
        urlMapping.put("/web", "io.github.yijunl.webapps.WebServlet");
        urlMapping.put("/user", "io.github.yijunl.webapps.UserServlet");
        urlMapping.put("/test", "io.github.yijunl.webapps.TestServlet");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("enter url: ");
            String url = scanner.nextLine();

            if (url.equals("exit")) break;

            String targetClass = urlMapping.get(url);

            if (targetClass == null) {
                System.out.println("404 Not Found.");
                continue;
            }

            Servlet servlet = servletCache.get(targetClass);

            if (servlet == null) {
                Class<?> clazz = Class.forName(targetClass);
                servlet = (Servlet) clazz.getDeclaredConstructor().newInstance();
                System.out.println(targetClass + "first created");
                servletCache.put(targetClass, servlet);
            }

            servlet.service();
        }

    }
}