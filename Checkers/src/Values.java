import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Values {
    Random rand;

    Color boardColor1, boardColor2;

    Color chosenPieceColor;
    Color moveColor;
    Color attackColor;

    int allPiecesSum;
    int yellowPiecesSum;
    int bluePiecesSum;

    int chosenPieceInd;
    int chosenBlockInd;

    int mirroringActiveDelay;
    int mirroringInactiveDelay;
    int timerDelay;

    int blockCols, blockRows;
    int blocksSum;

    int attackedDfdsPieceInd;

    double screenW, screenH;
    double blockDiameter;

    double movingVel;
    double mirrorMoveVel;

    double blockDiagLength;

    Point2D.Double centerP;

    BufferedImage yellowPiecesImg, bluePiecesImg;

    String turn;

    char movingSide;

    boolean choosingOwnPiece;
    boolean choosingMove;
    boolean piecesMirroringAnimation;
    boolean pieceMovingAnimation;
    boolean mouseReleased;

    ArrayList<Color> blocksColors;
    ArrayList<Color> blocksDefColors;
    ArrayList<Double> horBlocksP;
    ArrayList<Double> verBlocksP;
    ArrayList<Double> atksMirrorLength;
    ArrayList<Double> dfdsMirrorLength;
    ArrayList<Double> atksMirroringStep;
    ArrayList<Double> dfdsMirroringStep;
    ArrayList<Point2D.Double> blocksP;
    ArrayList<Point2D.Double> atksP, dfdsP;
    ArrayList<Point2D.Double> atksDiagSpeed, dfdsDiagSpeed;
    ArrayList<Point2D.Double> atksStartingP, dfdsStartingP;
    ArrayList<Point2D.Double> atksEndP, dfdsEndP;
    ArrayList<Boolean> blocksOccupation;
    ArrayList<Boolean> blocksAtksOccupation;
    ArrayList<Boolean> blocksDfdsOccupation;

    private void init() {
        rand = new Random();

        boardColor1 = new Color(30, 190, 250);
        boardColor2 = new Color(153, 250, 250);
        chosenPieceColor = new Color(0, 250, 150);
        moveColor = new Color(200, 0, 200);
        attackColor = new Color(200, 70, 70);

        timerDelay = 1;
        allPiecesSum = 24;
        yellowPiecesSum = 12; bluePiecesSum = 12;
        blockCols = 8; blockRows = 8;
        blockDiameter = 100;
        blockDiagLength = Math.sqrt(blockDiameter * blockDiameter + blockDiameter * blockDiameter);
        screenW = blockCols * blockDiameter;
        screenH = blockRows * blockDiameter;
        blocksSum = blockCols * blockRows;
        mirroringActiveDelay = 50;
        mirroringInactiveDelay = mirroringActiveDelay;
        movingVel = 4;
        mirrorMoveVel = 66.75;

        centerP = new Point2D.Double(screenW / 2, screenH / 2);

        turn = "Yellow";

        try {
            yellowPiecesImg = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/checkersP1.png")));
            bluePiecesImg = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/checkersP2.png")));
        } catch (IOException e) { throw new RuntimeException(e); }

        choosingOwnPiece = true;
        choosingMove = false;
        piecesMirroringAnimation = false;
        mouseReleased = true;

        horBlocksP = new ArrayList<>();
        verBlocksP = new ArrayList<>();
        blocksP = new ArrayList<>();
        blocksColors = new ArrayList<>();
        blocksDefColors = new ArrayList<>();
        atksP = new ArrayList<>();
        dfdsP = new ArrayList<>();
        atksDiagSpeed = new ArrayList<>();
        dfdsDiagSpeed = new ArrayList<>();
        atksStartingP = new ArrayList<>();
        dfdsStartingP = new ArrayList<>();
        atksEndP = new ArrayList<>();
        dfdsEndP = new ArrayList<>();
        atksMirrorLength = new ArrayList<>();
        dfdsMirrorLength = new ArrayList<>();
        atksMirroringStep = new ArrayList<>();
        dfdsMirroringStep = new ArrayList<>();
        blocksOccupation = new ArrayList<>();
        blocksAtksOccupation = new ArrayList<>();
        blocksDfdsOccupation = new ArrayList<>();
    }

    private void config() {
        for (int i = 0; i < blockCols; i++) {
            horBlocksP.add(i * blockDiameter);
            for (int j = 0; j < blockRows; j++) {
                blocksP.add(new Point2D.Double(j * blockDiameter, i * blockDiameter));
                if(i == 0) { verBlocksP.add(j * blockDiameter); }
            }
        }

        for (int i = 0; i < blockCols; i++) {
            for (int j = 0; j < blockRows; j++) {
                Color color = i % 2 == 0 ? (j % 2 == 0 ? boardColor1 : boardColor2) : (j % 2 == 0 ? boardColor2 : boardColor1);

                blocksColors.add(color);
                blocksDefColors.add(color);
            }
        }

        atksP.add(new Point2D.Double(blockDiameter, screenH - blockDiameter));
        atksP.add(new Point2D.Double(blockDiameter * 3, screenH - blockDiameter));
        atksP.add(new Point2D.Double(blockDiameter * 5, screenH - blockDiameter));
        atksP.add(new Point2D.Double(blockDiameter * 7, screenH - blockDiameter));
        atksP.add(new Point2D.Double(0, screenH - blockDiameter * 2));
        atksP.add(new Point2D.Double(blockDiameter * 2, screenH - blockDiameter * 2));
        atksP.add(new Point2D.Double(blockDiameter * 4, screenH - blockDiameter * 2));
        atksP.add(new Point2D.Double(blockDiameter * 6, screenH - blockDiameter * 2));
        atksP.add(new Point2D.Double(blockDiameter, screenH - blockDiameter * 3));
        atksP.add(new Point2D.Double(blockDiameter * 3, screenH - blockDiameter * 3));
        atksP.add(new Point2D.Double(blockDiameter * 5, screenH - blockDiameter * 3));
        atksP.add(new Point2D.Double(blockDiameter * 7, screenH - blockDiameter * 3));

        dfdsP.add(new Point2D.Double(0, 0));
        dfdsP.add(new Point2D.Double(blockDiameter * 2, 0));
        dfdsP.add(new Point2D.Double(blockDiameter * 4, 0));
        dfdsP.add(new Point2D.Double(blockDiameter * 6, 0));
        dfdsP.add(new Point2D.Double(blockDiameter,  blockDiameter));
        dfdsP.add(new Point2D.Double(blockDiameter * 3, blockDiameter));
        dfdsP.add(new Point2D.Double(blockDiameter * 5, blockDiameter));
        dfdsP.add(new Point2D.Double(blockDiameter * 7, blockDiameter));
        dfdsP.add(new Point2D.Double(0, blockDiameter * 2));
        dfdsP.add(new Point2D.Double(blockDiameter * 2, blockDiameter * 2));
        dfdsP.add(new Point2D.Double(blockDiameter * 4, blockDiameter * 2));
        dfdsP.add(new Point2D.Double(blockDiameter * 6, blockDiameter * 2));

        for (Point2D.Double blockP : blocksP) {
            blocksAtksOccupation.add(atksP.contains(blockP));
            blocksDfdsOccupation.add(dfdsP.contains(blockP));
            blocksOccupation.add(atksP.contains(blockP) || dfdsP.contains(blockP));
        }
    }

    GamePanel gp;
    public Values(GamePanel game) {
        this.gp = game;
        init(); config();
    }
}
