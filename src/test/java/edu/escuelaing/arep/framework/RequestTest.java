package edu.escuelaing.arep.framework;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

class RequestTest {
    
    @Test
    void testSimpleRequest() throws Exception {
        String httpRequest = "GET /hello HTTP/1.1\r\n" +
                           "Host: localhost:8080\r\n" +
                           "\r\n";
        
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(new ByteArrayInputStream(httpRequest.getBytes()))
        );
        
        Request request = new Request(reader);
        
        assertEquals("GET", request.getMethod());
        assertEquals("/hello", request.getPath());
    }
    
    @Test
    void testRequestWithQueryParams() throws Exception {
        String httpRequest = "GET /hello?name=Pedro&age=25 HTTP/1.1\r\n" +
                           "Host: localhost:8080\r\n" +
                           "\r\n";
        
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(new ByteArrayInputStream(httpRequest.getBytes()))
        );
        
        Request request = new Request(reader);
        
        assertEquals("GET", request.getMethod());
        assertEquals("/hello", request.getPath());
        assertEquals("Pedro", request.getValues("name"));
        assertEquals("25", request.getValues("age"));
    }
    
    @Test
    void testRequestWithMissingParam() throws Exception {
        String httpRequest = "GET /hello?name=Pedro HTTP/1.1\r\n" +
                           "Host: localhost:8080\r\n" +
                           "\r\n";
        
        BufferedReader reader = new BufferedReader(
            new InputStreamReader(new ByteArrayInputStream(httpRequest.getBytes()))
        );
        
        Request request = new Request(reader);
        
        assertEquals("Pedro", request.getValues("name"));
        assertEquals("", request.getValues("nonexistent"));
    }
}
