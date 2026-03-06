import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        ImageIcon icon = new ImageIcon("/checkersIcon.png");

        JFrame frame = new JFrame("CHECKERS");
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setIconImage(icon.getImage());
        frame.add(new GamePanel());
        frame.pack();
    }
}