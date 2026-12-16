package io.github.yijunl.spec;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class HttpResponse {
    private final String CRLF = "\r\n";
    private final OutputStream out;
    private String status = "200 OK";
    private String contentType = "text/html; charset=utf-8";

    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();

    public HttpResponse(OutputStream out) {
        this.out = out;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public void setContentType(String contentType){
        this.contentType = contentType;
    }

    public void write(String data) throws IOException {
        if (data != null){
            buffer.write(data.getBytes());
        }
    }

    public void finish() throws IOException{
        byte[] bodyBytes = buffer.toByteArray();

        String responseHeader =
            "HTTP/1.1 " + status + CRLF +
            "Content-Type: " + contentType + CRLF +
            "Content-Length: " + bodyBytes.length + CRLF +
            CRLF;

        out.write(responseHeader.getBytes());
        out.write(bodyBytes);
        out.flush();
    }
}
