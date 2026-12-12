package io.github.yijunl.spec;

import java.io.IOException;
import java.io.Writer;

public abstract class HttpServlet implements Servlet{
    private final String message;

    public HttpServlet(String message) {
        this.message = message;
    }

    @Override
    public void service() {
        System.out.println(message);
    }

    public void service(Writer output) throws IOException {
        output.write(message + "\n");
        output.flush();
    }
}
