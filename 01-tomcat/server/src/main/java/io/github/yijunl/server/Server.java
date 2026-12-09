package io.github.yijunl.server;

import io.github.yijunl.spec.Servlet;

import java.util.Map;
import java.util.HashMap;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedWriter;
import java.io.OutputStreamWriter;

public class Server {

    private final static Map<String, String> urlMapping = new HashMap<>();
    private final static Map<String, Servlet> servletCache = new HashMap<>();

    public static void main(String[] args) throws Exception {
        urlMapping.put("/web", "io.github.yijunl.webapps.WebServlet");
        urlMapping.put("/user", "io.github.yijunl.webapps.UserServlet");
        urlMapping.put("/test", "io.github.yijunl.webapps.TestServlet");


        try (ServerSocket ss = new ServerSocket(8999)) {
            while (true) {
                Socket cs = ss.accept();
                try (cs; BufferedReader in = new BufferedReader(new InputStreamReader(cs.getInputStream())); BufferedWriter out = new BufferedWriter(new OutputStreamWriter(cs.getOutputStream()));) {
                    while (true) {
                        out.write("enter url: ");
                        out.flush();

                        String url = in.readLine();

                        if (url == null || "exit".equals(url)) {
                            out.write("Disconnect\n");
                            out.flush();
                            break;
                        }

                        String targetClass = urlMapping.get(url);

                        if (targetClass == null) {
                            out.write("404 Not Found.\n");
                            out.flush();
                            continue;
                        }

                        Servlet servlet = servletCache.get(targetClass);

                        if (servlet == null) {
                            Class<?> clazz = Class.forName(targetClass);
                            servlet = (Servlet) clazz.getDeclaredConstructor().newInstance();
                            out.write(targetClass + "first created\n");
                            out.flush();
                            servletCache.put(targetClass, servlet);
                        }

                        servlet.service();
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}