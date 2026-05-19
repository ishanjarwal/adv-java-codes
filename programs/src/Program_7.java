import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.*;

public class Program_7 {
    public static void main(String[] args) throws Exception {
        URI uri = new URI("https://www.google.com/search?q=java");
        URL url = uri.toURL();
        System.out.println("Protocol : " + url.getProtocol());
        System.out.println("Host : " + url.getHost());
        System.out.println("Port : " + url.getPort());
        System.out.println("Path : " + url.getPath());
        System.out.println("Query : " + url.getQuery());

        URLConnection connection = url.openConnection();

        BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));

        String line;
        while ((line = br.readLine()) != null) {
            // System.out.println(line);
        }
        br.close();

    }
}