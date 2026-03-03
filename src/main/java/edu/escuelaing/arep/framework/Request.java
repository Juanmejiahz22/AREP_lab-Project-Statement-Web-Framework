package edu.escuelaing.arep.framework;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Request {
    
    private String method;
    private String path;
    private final Map<String, String> queryParams;
    private final Map<String, String> headers;
    
    public Request(BufferedReader reader) throws IOException {
        this.queryParams = new HashMap<>();
        this.headers = new HashMap<>();
        parseRequest(reader);
    }
    
    private void parseRequest(BufferedReader reader) throws IOException {
        String requestLine = reader.readLine();
        if (requestLine == null || requestLine.isEmpty()) {
            return;
        }
        
        String[] parts = requestLine.split(" ");
        if (parts.length >= 2) {
            this.method = parts[0];
            parsePathAndQuery(parts[1]);
        }
        
        String line;
        while ((line = reader.readLine()) != null && !line.isEmpty()) {
            int colonIndex = line.indexOf(":");
            if (colonIndex > 0) {
                String headerName = line.substring(0, colonIndex).trim();
                String headerValue = line.substring(colonIndex + 1).trim();
                headers.put(headerName.toLowerCase(), headerValue);
            }
        }
    }
    
    private void parsePathAndQuery(String uri) {
        int queryIndex = uri.indexOf("?");
        if (queryIndex == -1) {
            this.path = uri;
        } else {
            this.path = uri.substring(0, queryIndex);
            String queryString = uri.substring(queryIndex + 1);
            parseQueryParams(queryString);
        }
    }
    
    private void parseQueryParams(String queryString) {
        String[] pairs = queryString.split("&");
        for (String pair : pairs) {
            int eqIndex = pair.indexOf("=");
            if (eqIndex > 0) {
                String key = pair.substring(0, eqIndex);
                String value = pair.substring(eqIndex + 1);
                queryParams.put(key, value);
            }
        }
    }
    
    public String getValues(String name) {
        return queryParams.getOrDefault(name, "");
    }
    
    public String getMethod() {
        return method;
    }
    
    public String getPath() {
        return path;
    }
    
    public Map<String, String> getQueryParams() {
        return new HashMap<>(queryParams);
    }
    
    public String getHeader(String name) {
        return headers.get(name.toLowerCase());
    }
}
