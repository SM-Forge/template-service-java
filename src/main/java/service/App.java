package service;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicLong;

/** Minimal HTTP service: /health, /metrics (Prometheus text), /. JDK only, no framework. */
public final class App {
  private final AtomicLong requests = new AtomicLong();

  public HttpServer start(int port) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
    server.createContext("/", this::handle);
    server.start();
    return server;
  }

  private void handle(HttpExchange ex) throws IOException {
    requests.incrementAndGet();
    switch (ex.getRequestURI().getPath()) {
      case "/health" -> send(ex, 200, "application/json", "{\"status\":\"ok\"}");
      case "/metrics" -> send(ex, 200, "text/plain; version=0.0.4",
          "# TYPE http_requests_total counter\nhttp_requests_total " + requests.get() + "\n");
      case "/" -> send(ex, 200, "application/json", "{\"service\":\"service\"}");
      default -> send(ex, 404, "text/plain", "");
    }
  }

  private static void send(HttpExchange ex, int status, String type, String body) throws IOException {
    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
    ex.getResponseHeaders().set("Content-Type", type);
    ex.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
    try (var out = ex.getResponseBody()) {
      out.write(bytes);
    }
  }
}
