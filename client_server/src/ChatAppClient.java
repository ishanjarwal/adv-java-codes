import java.io.*;
import java.net.*;

public class ChatAppClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to server");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println("Server: " + msg);
                }
            } catch (IOException e) {
                // connection closed
                System.out.print("Connection Closed");
            }
        }).start();

        String line;
        while ((line = console.readLine()) != null) {
            out.println(line);
        }

        socket.close();
    }
}
