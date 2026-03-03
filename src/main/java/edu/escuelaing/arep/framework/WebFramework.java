package edu.escuelaing.arep.framework;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class WebFramework {
    
    private static final int DEFAULT_PORT = 8080;
    private static final Map<String, RouteHandler> routes = new ConcurrentHashMap<>();
    private static String staticFilesLocation = "";
    private static boolean isRunning = false;
    
    public static void get(String path, RouteHandler handler) {
        routes.put(path, handler);
        System.out.println("Registered route: GET " + path);
    }
    
    public static void staticfiles(String location) {
        staticFilesLocation = location;
        System.out.println("Static files location: " + location);
    }
    
    public static void start() {
        start(DEFAULT_PORT);
    }
    
    public static void start(int port) {
        if (isRunning) {
            System.out.println("Server is already running");
            return;
        }
        
        isRunning = true;
        System.out.println("Starting server on port " + port);
        System.out.println("Routes: " + routes.keySet());
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server ready at http://localhost:" + port);
            
            while (isRunning) {
                Socket clientSocket = serverSocket.accept();
                handleRequest(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    
    private static void handleRequest(Socket clientSocket) {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            OutputStream out = clientSocket.getOutputStream()
        ) {
            Request request = new Request(in);
            Response response = new Response(out);
            
            if (request.getPath() == null || request.getPath().isEmpty()) {
                send404(response);
                return;
            }
            
            System.out.println(request.getMethod() + " " + request.getPath());
            
            if (routes.containsKey(request.getPath())) {
                handleRoute(request, response);
            } else {
                handleStaticFile(request, response);
            }
            
        } catch (Exception e) {
            System.err.println("Request error: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
            }
        }
    }
    
    private static void handleRoute(Request request, Response response) {
        try {
            RouteHandler handler = routes.get(request.getPath());
            String result = handler.handle(request, response);
            response.setContentType("text/plain; charset=UTF-8");
            response.write(result);
        } catch (Exception e) {
            System.err.println("Handler error: " + e.getMessage());
            try {
                response.setStatus(500);
                response.write("Internal Server Error");
            } catch (IOException ex) {
            }
        }
    }
    
    private static void handleStaticFile(Request request, Response response) {
        try {
            String filePath = request.getPath();
            if (filePath.startsWith("/")) {
                filePath = filePath.substring(1);
            }
            
            Path path = findStaticFile(filePath);
            
            if (path != null && Files.exists(path) && !Files.isDirectory(path)) {
                byte[] content = Files.readAllBytes(path);
                String contentType = getContentType(filePath);
                response.writeBinary(content, contentType);
            } else {
                send404(response);
            }
        } catch (IOException e) {
            send404(response);
        }
    }
    
    private static Path findStaticFile(String filePath) {
        String[] locations = {
            "target/classes" + staticFilesLocation + "/" + filePath,
            "src/main/resources" + staticFilesLocation + "/" + filePath,
            staticFilesLocation + "/" + filePath,
            filePath
        };
        
        for (String location : locations) {
            Path path = Paths.get(location);
            if (Files.exists(path) && !Files.isDirectory(path)) {
                return path;
            }
        }
        
        return null;
    }
    
    private static String getContentType(String fileName) {
        if (fileName.endsWith(".html")) return "text/html";
        if (fileName.endsWith(".css")) return "text/css";
        if (fileName.endsWith(".js")) return "application/javascript";
        if (fileName.endsWith(".json")) return "application/json";
        if (fileName.endsWith(".png")) return "image/png";
        if (fileName.endsWith(".jpg") || fileName.endsWith(".jpeg")) return "image/jpeg";
        if (fileName.endsWith(".gif")) return "image/gif";
        if (fileName.endsWith(".svg")) return "image/svg+xml";
        if (fileName.endsWith(".ico")) return "image/x-icon";
        return "application/octet-stream";
    }
    
    private static void send404(Response response) {
        try {
            response.setStatus(404);
            response.setContentType("text/html");
            response.write("<html><body><h1>404 - Not Found</h1></body></html>");
        } catch (IOException e) {
        }
    }
    
    public static void stop() {
        isRunning = false;
    }
}
