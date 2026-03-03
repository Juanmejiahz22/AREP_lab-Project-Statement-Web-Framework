package edu.escuelaing.arep.framework;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

public class Response {
    
    private final OutputStream outputStream;
    private int statusCode;
    private String contentType;
    
    public Response(OutputStream outputStream) {
        this.outputStream = outputStream;
        this.statusCode = 200;
        this.contentType = "text/plain";
    }
    
    public void setStatus(int code) {
        this.statusCode = code;
    }
    
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }
    
    public void write(String content) throws IOException {
        PrintWriter writer = new PrintWriter(outputStream, true);
        writer.println("HTTP/1.1 " + statusCode + " OK");
        writer.println("Content-Type: " + contentType);
        writer.println("Content-Length: " + content.getBytes().length);
        writer.println();
        writer.println(content);
        writer.flush();
    }
    
    public void writeBinary(byte[] content, String contentType) throws IOException {
        this.contentType = contentType;
        PrintWriter writer = new PrintWriter(outputStream, true);
        writer.println("HTTP/1.1 " + statusCode + " OK");
        writer.println("Content-Type: " + contentType);
        writer.println("Content-Length: " + content.length);
        writer.println();
        writer.flush();
        outputStream.write(content);
        outputStream.flush();
    }
}
