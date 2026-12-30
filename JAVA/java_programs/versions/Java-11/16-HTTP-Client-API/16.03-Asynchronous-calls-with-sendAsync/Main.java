import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/item/", ex -> {
            String id = ex.getRequestURI().getPath().substring("/item/".length());
            byte[] body = ("item-" + id).getBytes();
            ex.sendResponseHeaders(200, body.length);
            ex.getResponseBody().write(body);
            ex.close();
        });
        server.start();
        try {
            HttpClient client = HttpClient.newHttpClient();
            String base = "http://127.0.0.1:" + server.getAddress().getPort() + "/item/";

            // Send three requests without waiting between them
            List<CompletableFuture<String>> calls = List.of("1", "2", "3").stream()
                    .map(id -> HttpRequest.newBuilder(URI.create(base + id)).build())
                    .map(req -> client.sendAsync(req, BodyHandlers.ofString())
                            .thenApply(HttpResponse::body))
                    .toList();

            System.out.println("requests sent");
            calls.forEach(call -> System.out.println(call.join()));
        } finally {
            server.stop(0);
        }
    }
}
