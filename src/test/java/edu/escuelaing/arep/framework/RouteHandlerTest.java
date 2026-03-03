package edu.escuelaing.arep.framework;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class RouteHandlerTest {
    
    @Test
    void testLambdaExecution() throws Exception {
        RouteHandler handler = (req, resp) -> "test response";
        
        String result = handler.handle(null, null);
        
        assertEquals("test response", result);
    }
    
    @Test
    void testLambdaWithRequest() throws Exception {
        RouteHandler handler = (req, resp) -> "Hello " + req.getValues("name");
        
        java.io.ByteArrayInputStream inputStream = 
            new java.io.ByteArrayInputStream("GET /test?name=John HTTP/1.1\r\n\r\n".getBytes());
        java.io.BufferedReader reader = 
            new java.io.BufferedReader(new java.io.InputStreamReader(inputStream));
        
        Request request = new Request(reader);
        String result = handler.handle(request, null);
        
        assertEquals("Hello John", result);
    }
}
