import java.rmi.*;
import java.rmi.server.*;

// Remote Interface
interface AddInterface extends Remote {
    int add(int a, int b) throws RemoteException;
}

// Remote Object Implementation
class AddImpl extends UnicastRemoteObject implements AddInterface {

    // Constructor
    AddImpl() throws RemoteException {
        super();
    }

    // Method implementation
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }
}

// Server Class
public class AdditionServer {

    public static void main(String[] args) {

        try {
            // Create remote object
            AddImpl obj = new AddImpl();

            // Bind object with name
            Naming.rebind("rmi://localhost/AddService", obj);

            System.out.println("Server Started...");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}