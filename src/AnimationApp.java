import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationApp extends JPanel implements ActionListener {
    private ImageIcon[] frames;
    private int currentFrame = 0;
    private Timer timer;

    public AnimationApp() {
        // Пример: загрузка кадров (замените на свои пути)
        frames = new ImageIcon[4];
        for (int i = 0; i < frames.length; i++) {
            frames[i] = new ImageIcon("frame" + (i + 1) + ".png"); // Укажите правильные пути
        }

        timer = new Timer(200, this); // 200 мс между кадрами
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (frames[currentFrame] != null) {
            frames[currentFrame].paintIcon(this, g, 100, 100);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        currentFrame = (currentFrame + 1) % frames.length;
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Animation");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(new AnimationApp());
        frame.setVisible(true);
    }
}