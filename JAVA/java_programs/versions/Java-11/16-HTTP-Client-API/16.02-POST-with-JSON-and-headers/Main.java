import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.net.http.*;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        // The server echoes back what it received
        server.createContext("/orders", ex -> {
            String received = new String(ex.getRequestBody().readAllBytes());
            String reply = ex.getRequestMethod() + " token=" + ex.getRequestHeaders().getFirst("X-Token")
                    + " body=" + received;
            ex.sendResponseHeaders(201, reply.getBytes().length);
            ex.getResponseBody().write(reply.getBytes());
            ex.close();
        });
        server.start();
        try {
            HttpClient client = HttpClient.newBuilder()
                    .connectTimeout(Duration.ofSeconds(2))
                    .build();
            // POST a JSON body with headers and a timeout
            HttpRequest request = HttpRequest.newBuilder(
                    URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/orders"))
                    .header("Content-Type", "application/json")
                    .header("X-Token", "demo")
                    .timeout(Duration.ofSeconds(5))
                    .POST(BodyPublishers.ofString("{\"item\":\"pen\",\"qty\":2}"))
                    .build();

            HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
            System.out.println(response.statusCode());
            System.out.println(response.body());
        } finally {
            server.stop(0);
        }
    }
}
