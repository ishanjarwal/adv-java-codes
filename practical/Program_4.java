import java.net.InetAddress;

public class Program_4 {
    public static void main(String[] args) {
        try {
            // 1. Show IP address of localhost
            InetAddress localHost = InetAddress.getLocalHost();
            System.out.println("Localhost IP Address: " + localHost.getHostAddress());

            System.out.println();

            // 2. Show IP address of any website entered by user
            String website = "www.youtube.com";

            InetAddress websiteIP = InetAddress.getByName(website);
            System.out.println("IP Address of " + website + ": " + websiteIP.getHostAddress());

            InetAddress hostname = InetAddress.getHostAddress("www.youtube.com");

        } catch (Exception e) {
            System.out.println("Invalid website or unable to find IP address.");
        }
    }
}
