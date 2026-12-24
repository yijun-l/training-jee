package io.github.yijunl.spec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class HttpRequest {
    private String method;
    private String path;
    private String host;
    private ServletContext servletContext;

    private HttpRequest() {}

    public String getMethod(){
        return method;
    }

    public String getPath(){
        return path;
    }

    public String getHost(){
        return host;
    }

    public void setServletContext(ServletContext servletContext) {
        this.servletContext = servletContext;
    }

    public ServletContext getServletContext(){
        return servletContext;
    }

    public static HttpRequest parse(InputStream in) throws IOException {
        HttpRequest req = new HttpRequest();

        String requestLine = readLine(in);
        if (requestLine == null){
            return null;
        }
        String[] parts = requestLine.split(" ");
        req.method = parts[0];
        req.path = parts[1];

        String line;
        while ((line = readLine(in)) != null && !line.isEmpty()){
            int colonIndex = line.indexOf(":");
            if (colonIndex > 0){
                String key = line.substring(0, colonIndex).trim();
                String value = line.substring(colonIndex + 1).trim();
                if ("host".equalsIgnoreCase(key)) {
                    req.host = value;
                }
            }
        }

        return req;
    }

    private static String readLine(InputStream in) throws IOException{
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int b;
        while ((b = in.read()) != -1){
            if (b == '\r'){
                int next = in.read();
                if (next == '\n'){
                    break;
                }
                buffer.write(b);
                if (next != -1){
                    buffer.write(next);
                }
            } else {
                buffer.write(b);
            }
        }
        if (b == -1 && buffer.size() == 0){
            return null;
        }
        return buffer.toString();
    }
}
