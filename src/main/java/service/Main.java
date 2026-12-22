package service;

public final class Main {
  public static void main(String[] args) throws Exception {
    int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
    var server = new App().start(port);
    System.out.println("{\"level\":\"info\",\"msg\":\"listening\",\"port\":" + port + "}");
    Runtime.getRuntime().addShutdownHook(new Thread(() -> server.stop(1)));
  }
}
