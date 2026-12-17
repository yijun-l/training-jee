package io.github.yijunl.spec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {
    private final String method;
    private final String path;
    private final Map<String, String> headers = new HashMap<>();

    public HttpRequest(String method, String path) {
        this.method = method;
        this.path = path;
    }

    public void setHeaders(String key, String value){
        headers.put(key, value);
    }

    public String getMethod(){
        return this.method;
    }

    public String getPath(){
        return this.path;
    }

    public Map<String, String> getHeaders(){
        return headers;
    }

    public static HttpRequest parse(InputStream in) throws IOException {
        String requestLine = readLine(in);
        if (requestLine == null){
            return null;
        }
        String[] parts = requestLine.split(" ");
        HttpRequest req = new HttpRequest(parts[0], parts[1]);

        String line;
        while ((line = readLine(in))!= null && !line.isEmpty()){
            int colonIndex = line.indexOf(":");
            if (colonIndex > 0){
                String key = line.substring(0, colonIndex).trim();
                String value = line.substring(colonIndex + 1).trim();
                req.setHeaders(key, value);
            }
        }

        return req;
    }

    private static String readLine(InputStream in) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        int b;
        while((b = in.read()) != -1){
            if ( b == '\r'){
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
