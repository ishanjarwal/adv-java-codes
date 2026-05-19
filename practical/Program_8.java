import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

public class Program_8 {
    public static void main(String[] args) throws Exception {
        URI uri = new URI("https://jsonplaceholder.typicode.com/posts/1");
        URL url = uri.toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();

        con.setRequestMethod("GET");

        int responseCode = con.getResponseCode();
        System.out.println("Response code : " + responseCode);

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();
    }
}
