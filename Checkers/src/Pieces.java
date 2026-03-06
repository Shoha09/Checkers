import java.awt.*;
import java.awt.geom.Point2D;
import java.util.ArrayList;

public class Pieces {
    GamePanel g;
    public Pieces(GamePanel game) {
        this.g = game;
    }

    public int findFigureInd(Point2D.Double p, ArrayList<Point2D.Double> pCoords) {
        Point roundP = new Point(p.x > 99 ? Integer.parseInt(String.valueOf(p.x).charAt(0) + "00") : 0, p.y > 99 ? Integer.parseInt(String.valueOf(p.y).charAt(0) + "00") : 0);
        for(int i = 0; i < pCoords.size(); i++) {
            if(pCoords.get(i).x == roundP.x && pCoords.get(i).y == roundP.y) { return i;}
        }
        return -1;
    }

    public ArrayList<Point2D.Double> roundPositions(ArrayList<Point2D.Double> piecesP) {
        for (int i = 0; i < piecesP.size(); i++) {
            int intX = (int) piecesP.get(i).x;
            int intY = (int) piecesP.get(i).y;

            int closestXDistance = 9999;
            int closestYDistance = closestXDistance;

            int closestXDInd = 0;
            int closestYDInd = 0;

            for (int j = 0; j < g.v.horBlocksP.size(); j++) {
                if(Math.abs(g.v.horBlocksP.get(j) - intX) < closestXDistance) {
                    closestXDistance = (int) Math.abs(g.v.horBlocksP.get(j) - intX);
                    closestXDInd = j;
                }
            }
            for (int j = 0; j < g.v.verBlocksP.size(); j++) {
                if(Math.abs(g.v.verBlocksP.get(j) - intY) < closestYDistance) {
                    closestYDistance = (int) Math.abs(g.v.verBlocksP.get(j) - intY);
                    closestYDInd = j;
                }
            }

            double roundX = intX < 0 ? 0 : g.v.horBlocksP.get(closestXDInd);
            double roundY = intY < 0 ? 0 : g.v.verBlocksP.get(closestYDInd);

            Point2D.Double newP = new Point2D.Double(roundX, roundY);

            piecesP.set(i, newP);
        }
        return piecesP;
    }
    
    public void draw(Graphics2D g2) {
        for (int i = 0; i < g.v.atksP.size(); i++) {
            g2.drawImage(g.v.yellowPiecesImg, (int) g.v.atksP.get(i).x, (int) g.v.atksP.get(i).y, (int) g.brd.g.v.blockDiameter, (int) g.brd.g.v.blockDiameter, null);
        }
        for (int i = 0; i < g.v.dfdsP.size(); i++) {
            g2.drawImage(g.v.bluePiecesImg, (int) g.v.dfdsP.get(i).x, (int) g.v.dfdsP.get(i).y, (int) g.brd.g.v.blockDiameter, (int) g.brd.g.v.blockDiameter, null);
        }

        g2.setFont(new Font("Arial Black", Font.PLAIN, 20));
        for (int i = 0; i < g.v.blocksSum; i++) {
//            g2.setColor(Color.green);
//            String tag1;
//            if(g.v.blocksDfdsOccupation.get(i)) { tag1 = "their"; }
//            else { tag1 = ""; }
//            g2.drawString(tag1, (int) g.v.blocksP.get(i).x + 10, (int) g.v.blocksP.get(i).y + 30);
//
//            g2.setColor(Color.red);
//            String tag2;
//            if(g.v.blocksAtksOccupation.get(i)) { tag2 = "our"; }
//            else { tag2 = ""; }
//            g2.drawString(tag2, (int) g.v.blocksP.get(i).x + 10, (int) g.v.blocksP.get(i).y + 30);

            g2.setColor(Color.red);
            if(g.v.blocksDfdsOccupation.get(i)) {
                g2.drawString("occup", (int) g.v.blocksP.get(i).x + 10, (int) g.v.blocksP.get(i).y + 30);
            }

            g2.setColor(Color.gray);
            if(!g.v.blocksDfdsOccupation.get(i) && !g.v.blocksAtksOccupation.get(i)) {
                g2.drawString("empty", (int) g.v.blocksP.get(i).x + 10, (int) g.v.blocksP.get(i).y + 30);
            }
        }
    }

    public void removePieceFromLists(int index) {
        g.v.dfdsMirrorLength.remove(index);
        g.v.dfdsMirroringStep.remove(index);
        g.v.dfdsDiagSpeed.remove(index);
        g.v.dfdsP.remove(index);
        g.v.dfdsStartingP.remove(index);
        g.v.dfdsEndP.remove(index);

        if(g.v.turn.equals("Yellow")) { g.v.yellowPiecesSum--; }
        if(g.v.turn.equals("Blue")) { g.v.bluePiecesSum--; }

        g.v.attackedDfdsPieceInd = -1;
    }
}