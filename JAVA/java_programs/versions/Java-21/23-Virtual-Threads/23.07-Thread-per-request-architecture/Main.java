import com.sun.net.httpserver.HttpServer;
import java.net.*;
import java.net.http.*;
import java.util.concurrent.*;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 1024);
        // One virtual thread per incoming request
        ExecutorService requestThreads = Executors.newVirtualThreadPerTaskExecutor();
        server.setExecutor(requestThreads);
        server.createContext("/account", ex -> {
            try { Thread.sleep(200); } catch (InterruptedException ignored) { }    // "query the DB"
            byte[] body = ("virtual=" + Thread.currentThread().isVirtual()).getBytes();
            ex.sendResponseHeaders(200, body.length);
            ex.getResponseBody().write(body);
            ex.close();
        });
        server.start();

        try (var clients = Executors.newVirtualThreadPerTaskExecutor();
             var client = HttpClient.newHttpClient()) {                 // AutoCloseable since 21
            var request = HttpRequest.newBuilder(URI.create(
                    "http://127.0.0.1:" + server.getAddress().getPort() + "/account")).build();

            // Send 100 requests at once
            var futures = IntStream.range(0, 100)
                    .mapToObj(i -> clients.submit(
                            () -> client.send(request, HttpResponse.BodyHandlers.ofString()).body()))
                    .toList();

            int ok = 0;
            for (Future<String> future : futures) {
                if (future.get().equals("virtual=true")) ok++;    // get() waits for the response
            }
            System.out.println("responses served on virtual threads: " + ok);
        } finally {
            server.stop(0);
            requestThreads.shutdown();
        }
    }
}
