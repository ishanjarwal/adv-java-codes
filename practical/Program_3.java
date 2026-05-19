import javax.swing.JButton;
import javax.swing.JFrame;

public class Program_3 {
    public static void main(String[] args) throws Exception {
        // 1. Create JFrame (Main window)
        JFrame frame = new JFrame("My first Java GUI");

        JButton button = new JButton("Click Me");

        frame.add(button);
        frame.setSize(600, 400);

        // close program on window close
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make frame visible
        frame.setVisible(true);

    }
}
