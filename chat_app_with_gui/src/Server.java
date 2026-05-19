import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(5000);
        Socket socket = serverSocket.accept();

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        JFrame frame = new JFrame("Server");
        JTextArea chat = new JTextArea();
        JTextField input = new JTextField();
        JButton send = new JButton("Send");

        chat.setEditable(false);
        frame.setLayout(new BorderLayout());
        frame.add(new JScrollPane(chat), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(input, BorderLayout.CENTER);
        bottom.add(send, BorderLayout.EAST);
        frame.add(bottom, BorderLayout.SOUTH);

        send.addActionListener(e -> {
            String msg = input.getText();
            if (!msg.isEmpty()) {
                chat.append("server : " + msg + "\n");
                out.println(msg);
                input.setText("");
            }
        });

        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    chat.append("client : " + msg + "\n");
                }
            } catch (IOException ignored) {
            }
        }).start();

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
