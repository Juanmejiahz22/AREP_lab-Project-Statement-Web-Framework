package edu.escuelaing.arep.framework;

@FunctionalInterface
public interface RouteHandler {
    String handle(Request request, Response response) throws Exception;
}
