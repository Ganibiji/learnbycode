import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.file.*;
import java.time.Duration;

public class Main {
    static String describe(int status) {
        // Group status codes by their first digit
        return switch (status / 100) {
            case 2 -> "success";
            case 4 -> "client error";
            case 5 -> "server error, may retry";
            default -> "other";
        };
    }

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        // Test server with a fast, a failing and a slow path
        server.createContext("/", ex -> {
            String path = ex.getRequestURI().getPath();
            if (path.equals("/slow")) {
                try { Thread.sleep(1500); } catch (InterruptedException ignored) { }
            }
            int status = path.equals("/ok") ? 200 : path.equals("/boom") ? 500 : 404;
            byte[] body = path.getBytes();
            ex.sendResponseHeaders(status, body.length);
            ex.getResponseBody().write(body);
            ex.close();
        });
        server.start();
        try {
            HttpClient client = HttpClient.newHttpClient();
            String base = "http://127.0.0.1:" + server.getAddress().getPort();

            for (String path : new String[]{"/ok", "/missing", "/boom"}) {
                var res = client.send(HttpRequest.newBuilder(URI.create(base + path)).build(),
                        BodyHandlers.ofString());
                System.out.println(path + " " + res.statusCode() + " " + describe(res.statusCode()));
            }

            Path target = Files.createTempFile("download", ".txt");     // stream the body to disk
            client.send(HttpRequest.newBuilder(URI.create(base + "/ok")).build(), BodyHandlers.ofFile(target));
            System.out.println("saved: " + Files.readString(target));
            Files.delete(target);

            try {
                // A request timeout stops a slow call
                client.send(HttpRequest.newBuilder(URI.create(base + "/slow"))
                        .timeout(Duration.ofMillis(200)).build(), BodyHandlers.discarding());
            } catch (HttpTimeoutException e) {
                System.out.println("request timed out");
            } catch (IOException e) {
                System.out.println("I/O failure");
            }
        } finally {
            server.stop(0);
        }
    }
}
