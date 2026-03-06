import java.awt.*;
import java.awt.geom.Point2D;

public class Board {
    GamePanel g;
    public Board(GamePanel game) {
        this.g = game;
    }

    public int findBlockInd(Point2D.Double p) {
        for (int i = 0; i < g.v.blocksP.size(); i++) {
            if (
                    p.x >= g.v.blocksP.get(i).x &&
                            p.x < g.v.blocksP.get(i).x + g.v.blockDiameter &&
                            p.y >= g.v.blocksP.get(i).y &&
                            p.y < g.v.blocksP.get(i).y + g.v.blockDiameter
            ) {
                return i;
            }
        }
        return 0;
    }

    public void clearBoardColors() {
        g.v.blocksColors.clear();
        g.v.blocksColors.addAll(g.v.blocksDefColors);
    }

    public void updateAvailableBlocks() {
        for (Point2D.Double blockP : g.v.blocksP) {
            g.v.blocksAtksOccupation.set(g.v.blocksP.indexOf(blockP), g.v.atksP.contains(blockP));
            g.v.blocksDfdsOccupation.set(g.v.blocksP.indexOf(blockP), g.v.dfdsP.contains(blockP));

            g.v.blocksOccupation.set(g.v.blocksP.indexOf(blockP), g.v.atksP.contains(blockP) || g.v.dfdsP.contains(blockP));
        }
    }

    public void draw(Graphics2D g2) {
        for (int i = 0; i < g.v.blocksSum; i++) {
            g2.setColor(g.v.blocksColors.get(i));
            g2.fillRect((int) g.v.blocksP.get(i).x, (int) g.v.blocksP.get(i).y, (int) g.v.blockDiameter, (int) g.v.blockDiameter);
        }
    }
}
