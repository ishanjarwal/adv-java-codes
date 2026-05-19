import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        try {
            // Step 1: Create Server Socket at port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server is waiting for client...");

            // Step 2: Accept client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            // Step 3: Create input stream to receive data
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String message = br.readLine();
            System.out.println("Message from Client: " + message);

            // Step 4: Close connection
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}