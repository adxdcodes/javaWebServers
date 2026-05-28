
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 8010;
                int maxRetries = 5;
                int retries = 0;
                
                while (retries < maxRetries) {
                    try {
                        InetAddress address = InetAddress.getByName("localhost");
                        Socket socket = new Socket(address, port);

                        try (PrintWriter toSocket = new PrintWriter(socket.getOutputStream(), true); BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                            toSocket.println("Hellow from the client!!");
                            String line = fromSocket.readLine();
                            System.out.println("Response from the socket: " + line);
                            return;  // Success, exit
                        } catch (IOException e) {
                            e.printStackTrace();
                        }

                    } catch (IOException e) {
                        retries++;
                        if (retries < maxRetries) {
                            try {
                                Thread.sleep(500);  // Wait 500ms before retry
                            } catch (InterruptedException ie) {
                                ie.printStackTrace();
                            }
                        } else {
                            System.out.println("Failed to connect after " + maxRetries + " attempts");
                            e.printStackTrace();
                        }
                    }
                }
            }
        };
    }

    public static void main(String[] args) {
        Client client = new Client();
        for (int i = 0; i < 101; i++) {
            try {
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}
