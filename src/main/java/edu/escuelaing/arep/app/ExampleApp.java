package edu.escuelaing.arep.app;

import static edu.escuelaing.arep.framework.WebFramework.get;
import static edu.escuelaing.arep.framework.WebFramework.start;
import static edu.escuelaing.arep.framework.WebFramework.staticfiles;

public class ExampleApp {
    
    public static void main(String[] args) {
        staticfiles("/webroot");
        
        get("/App/hello", (req, resp) -> "Hello " + req.getValues("name"));
        
        get("/App/pi", (req, resp) -> String.valueOf(Math.PI));
        
        get("/App/sin", (req, resp) -> {
            String degrees = req.getValues("degrees");
            if (degrees.isEmpty()) {
                return "Please provide 'degrees' parameter";
            }
            try {
                double deg = Double.parseDouble(degrees);
                double radians = Math.toRadians(deg);
                return String.valueOf(Math.sin(radians));
            } catch (NumberFormatException e) {
                return "Invalid number format";
            }
        });
        
        get("/App/cos", (req, resp) -> {
            String degrees = req.getValues("degrees");
            if (degrees.isEmpty()) {
                return "Please provide 'degrees' parameter";
            }
            try {
                double deg = Double.parseDouble(degrees);
                double radians = Math.toRadians(deg);
                return String.valueOf(Math.cos(radians));
            } catch (NumberFormatException e) {
                return "Invalid number format";
            }
        });
        
        start();
    }
}
