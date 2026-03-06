import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePanel extends JPanel implements ActionListener {

    public Values v = new Values(this);
    public Pieces pcs = new Pieces(this);
    public Board brd = new Board(this);
    public MouseHandler mouseH = new MouseHandler(this);
    public Engine eng = new Engine(this);

    Timer timer = new Timer(v.timerDelay, this);

    public GamePanel() {
        this.setPreferredSize(new Dimension((int) v.screenW, (int) v.screenH));
        this.setFocusable(true);
        this.addMouseListener(mouseH);

        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        draw(g2);
        eng.timerInvoke();
    }

    private void draw(Graphics2D g2) {
        brd.draw(g2);
        pcs.draw(g2);
    }

    @Override
    public void actionPerformed(ActionEvent e) { repaint(); }
}
