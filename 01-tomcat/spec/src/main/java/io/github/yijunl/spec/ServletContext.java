package io.github.yijunl.spec;

public interface ServletContext {
    void setAttribute(String name, Object value);
    void removeAttribute(String name);
    Object getAttribute(String name);
    String getInitParameter(String name);
}
