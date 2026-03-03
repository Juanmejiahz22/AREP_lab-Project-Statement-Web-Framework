package edu.escuelaing.arep.framework;

import java.io.ByteArrayOutputStream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class ResponseTest {
    
    @Test
    void testTextResponse() throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Response response = new Response(outputStream);
        
        response.write("Hello World");
        
        String output = outputStream.toString();
        assertTrue(output.contains("HTTP/1.1 200 OK"));
        assertTrue(output.contains("Hello World"));
    }
    
    @Test
    void testStatusCode() throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Response response = new Response(outputStream);
        
        response.setStatus(404);
        response.write("Not Found");
        
        String output = outputStream.toString();
        assertTrue(output.contains("404"));
    }
    
    @Test
    void testContentType() throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Response response = new Response(outputStream);
        
        response.setContentType("application/json");
        response.write("{}");
        
        String output = outputStream.toString();
        assertTrue(output.contains("application/json"));
    }
    
    @Test
    void testBinaryResponse() throws Exception {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Response response = new Response(outputStream);
        
        byte[] data = {1, 2, 3, 4, 5};
        response.writeBinary(data, "application/octet-stream");
        
        byte[] output = outputStream.toByteArray();
        assertTrue(output.length > data.length);
    }
}
