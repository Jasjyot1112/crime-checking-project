import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;

public class SimpleWebServer {
    public static void main(String[] args) throws Exception {
        // Start server on port 8000
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        
        // Context to serve files from the /web folder
        server.createContext("/", new StaticFileHandler());
        server.setExecutor(null);
        server.start();
        
        System.out.println("==================================================");
        System.out.println("SERVER IS ONLINE!");
        System.out.println("Your localhost link: http://localhost:8000/demo_dashboard.html");
        System.out.println("==================================================");
    }

    static class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String uriPath = exchange.getRequestURI().getPath();
            if (uriPath.equals("/")) {
                uriPath = "/demo_dashboard.html";
            }
            
            File file = new File("web", uriPath);
            if (!file.exists() || file.isDirectory()) {
                String response = "404 (Not Found)\n";
                exchange.sendResponseHeaders(404, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
                return;
            }

            byte[] fileBytes = Files.readAllBytes(file.toPath());
            
            // Set basic content types
            if (uriPath.endsWith(".html")) exchange.getResponseHeaders().set("Content-Type", "text/html");
            else if (uriPath.endsWith(".css")) exchange.getResponseHeaders().set("Content-Type", "text/css");
            else if (uriPath.endsWith(".js")) exchange.getResponseHeaders().set("Content-Type", "application/javascript");

            exchange.sendResponseHeaders(200, fileBytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(fileBytes);
            os.close();
        }
    }
}
