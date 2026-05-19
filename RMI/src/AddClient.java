
import java.rmi.*;

public class AddClient {

    public static void main(String[] args) {

        try {
            // Lookup remote object
            AddInterface obj = (AddInterface) Naming.lookup("rmi://localhost/AddService");

            // Call remote method
            int result = obj.add(10, 20);

            System.out.println("Sum = " + result);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}