
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {

    public Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello from the server!");
                toClient.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) {
        Server server = new Server();
        int port = 8010;

        try {
            ServerSocket serverSocket = new ServerSocket(port, 50);  // Backlog of 50 pending connections
            while (true) {
                System.out.println("Server is listening on port: " + port);
                Socket acceptedConnection = serverSocket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(acceptedConnection));
                thread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
