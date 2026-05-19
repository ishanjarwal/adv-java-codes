import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Step 1: Connect to Server (localhost, port 5000)
            Socket socket = new Socket("localhost", 5000);

            // Step 2: Create output stream to send data
            PrintWriter pw = new PrintWriter(
                    socket.getOutputStream(), true);

            pw.println("Hello Server, this is Client!");

            // Step 3: Close connection
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}