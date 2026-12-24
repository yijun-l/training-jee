package io.github.yijunl.server.container;

import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;
import io.github.yijunl.spec.HttpServlet;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ServletContainer {

    private final Map<String, String> urlMapping = new ConcurrentHashMap<>();
    private final Map<String, HttpServlet> servletCache = new ConcurrentHashMap<>();
    private final ApplicationContext context = new ApplicationContext();

    public void registerServlet(String url, String className){
        urlMapping.put(url, className);
        System.out.println("Mapped " + url + " -> " + className);
    }

    public void dispatch(HttpRequest req, HttpResponse resp) throws Exception {
        String url = req.getPath();
        if (url == null){
            return;
        }

        String targetClass = urlMapping.get(url);

        if (targetClass == null) {
            resp.setStatus("404 Not Found");
            resp.write("<h1>404 Not Found</h1>");
            resp.finish();
            return;
        }

        HttpServlet servlet = servletCache.get(targetClass);

        if (servlet == null){
            System.out.println("Loading servlet: " + targetClass);
            Class<?> clazz = Class.forName(targetClass);
            servlet = (HttpServlet) clazz.getDeclaredConstructor().newInstance();
            servletCache.put(targetClass, servlet);
        }

        req.setServletContext(context);

        servlet.service(req, resp);
        resp.finish();
    }
}
