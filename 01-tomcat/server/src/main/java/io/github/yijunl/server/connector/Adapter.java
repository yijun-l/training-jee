package io.github.yijunl.server.connector;

import io.github.yijunl.spec.HttpRequest;
import io.github.yijunl.spec.HttpResponse;

@FunctionalInterface
public interface Adapter {
    void service(HttpRequest req, HttpResponse resp) throws Exception;
}
