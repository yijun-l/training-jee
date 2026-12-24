package io.github.yijunl.server.container;

import io.github.yijunl.spec.ServletContext;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ApplicationContext implements ServletContext {
    private final Map<String, Object> attributes = new ConcurrentHashMap<>();
    private final Map<String, String> initParameters = new ConcurrentHashMap<>();

    @Override
    public void setAttribute(String name, Object value) {
        if (value == null){
            removeAttribute(name);
        } else {
            attributes.put(name, value);
        }
    }

    @Override
    public void removeAttribute(String name) {
        attributes.remove(name);
    }

    @Override
    public Object getAttribute(String name) {
        return attributes.get(name);
    }

    @Override
    public String getInitParameter(String name) {
        return initParameters.get(name);
    }

    public void setInitParameters(String name, String value){
        initParameters.put(name, value);
    }
}
