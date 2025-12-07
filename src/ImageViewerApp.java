import javax.swing.*;
import java.awt.*;

public class ImageViewerApp {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide image path as command line argument.");
            return;
        }

        String imagePath = args[0];
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new JFrame("Image Viewer");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setSize(800, 600);

                ImageIcon icon = new ImageIcon(imagePath);
                if (icon.getIconWidth() == -1) {
                    JLabel errorLabel = new JLabel("Image not found: " + imagePath);
                    errorLabel.setHorizontalAlignment(JLabel.CENTER);
                    frame.add(errorLabel);
                } else {
                    JLabel label = new JLabel(icon);
                    label.setHorizontalAlignment(JLabel.CENTER);
                    frame.add(label);
                }

                frame.setVisible(true);
            }
        });
    }
}