import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseHandler implements MouseListener {

    GamePanel g;
    public MouseHandler(GamePanel game) {
        this.g = game;
    }
    @Override
    public void mouseClicked(MouseEvent e) {}
    @Override
    public void mousePressed(MouseEvent e) {
        if(g.v.mouseReleased) {
            g.eng.clickInvoke(e.getPoint());
            g.v.mouseReleased = false;
        }
    }
    @Override
    public void mouseReleased(MouseEvent e) {
        g.v.mouseReleased = true;
    }
    @Override
    public void mouseEntered(MouseEvent e) {}
    @Override
    public void mouseExited(MouseEvent e) {}
}
