import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Engine {

    GamePanel g;
    public Engine(GamePanel game) {
        this.g = game;
    }

    // THIS METHOD INVOKED BY MOUSE CLICK
    public void clickInvoke(Point clickPInt) {
        // converting double value to int value
        Point2D.Double clickPDouble = new Point2D.Double(clickPInt.x, clickPInt.y);

        if(g.v.choosingOwnPiece) {
            checkIfAtksPieceClicked(clickPDouble);
        }
        else if(g.v.choosingMove) {
            Color clickedBlockColor = g.v.blocksColors.get(g.brd.findBlockInd(clickPDouble));

            checkIfAtksPieceClickedAgain(clickPDouble, clickedBlockColor);
            checkIfAnyMoveMade(clickPDouble, clickedBlockColor);
        }
    }

    // THIS METHOD INVOKED BY TIMER
    public void timerInvoke() {
        if(g.v.pieceMovingAnimation) { movePiece(); }
        if(g.v.piecesMirroringAnimation) { mirrorMove(); }
    }

    // COLORING CHOSEN PIECE AND ITS AVAILABLE MOVES
    private void checkIfAtksPieceClicked(Point2D.Double clickP) {
        int clickedPieceInd = g.pcs.findFigureInd(clickP, g.v.atksP);

        // checking if player clicked own piece
        if(clickedPieceInd != -1) {
            // invoking coloring methods
            colorChosenPiece(clickP);
            colorMoves(clickP);
            colorAttackMoves(clickP);

            // updating data
            g.v.chosenPieceInd = clickedPieceInd;
            g.v.choosingMove = true;
            g.v.choosingOwnPiece = false;
        }
    }

    private void colorChosenPiece(Point2D.Double clickP) {
        g.v.blocksColors.set(g.brd.findBlockInd(clickP), g.v.chosenPieceColor);
    }

    private void colorMoves(Point2D.Double clickP) {
        // moving points
        Point2D.Double leftUpP = new Point2D.Double(clickP.x - g.v.blockDiameter, clickP.y - g.v.blockDiameter);
        Point2D.Double rightUpP = new Point2D.Double(clickP.x + g.v.blockDiameter, clickP.y - g.v.blockDiameter);

        // conditions
        boolean isLeftUpPointInsideBorders = leftUpP.x >= 0 && leftUpP.y >= 0;
        boolean isRightUpPointInsideBorders = rightUpP.x < g.v.screenW && rightUpP.y >= 0;

        boolean isLeftUpPointOccupied = g.v.blocksOccupation.get(g.brd.findBlockInd(leftUpP));
        boolean isRightUpPointOccupied = g.v.blocksOccupation.get(g.brd.findBlockInd(rightUpP));

        // statement conditions
        if(isLeftUpPointInsideBorders && !isLeftUpPointOccupied) {
            g.v.blocksColors.set(g.brd.findBlockInd(new Point2D.Double(leftUpP.x, leftUpP.y)), g.v.moveColor);
        }
        if(isRightUpPointInsideBorders && !isRightUpPointOccupied) {
            g.v.blocksColors.set(g.brd.findBlockInd(new Point2D.Double(rightUpP.x, rightUpP.y)), g.v.moveColor);
        }
    }

    private void colorAttackMoves(Point2D.Double clickP) {
        Point2D.Double leftUpP = new Point2D.Double(clickP.x - g.v.blockDiameter, clickP.y - g.v.blockDiameter);
        Point2D.Double rightUpP = new Point2D.Double(clickP.x + g.v.blockDiameter, clickP.y - g.v.blockDiameter);
        Point2D.Double leftUpFarP = new Point2D.Double(clickP.x - g.v.blockDiameter * 2, clickP.y - g.v.blockDiameter * 2);
        Point2D.Double rightUpFarP = new Point2D.Double(clickP.x + g.v.blockDiameter * 2, clickP.y - g.v.blockDiameter * 2);

        // conditions
        boolean isLeftUpFarPointInsideBorders = leftUpFarP.x >= 0 && leftUpFarP.y >= 0;
        boolean isRightUpFarPointInsideBorders = rightUpFarP.x < g.v.screenW && rightUpFarP.y >= 0;
        boolean isLeftUpPointOccupiedByDfds = g.v.blocksDfdsOccupation.get(g.brd.findBlockInd(leftUpP));
        boolean isRightUpPointOccupiedByDfds = g.v.blocksDfdsOccupation.get(g.brd.findBlockInd(rightUpP));
        boolean isLeftUpFarPointNotOccupied = !g.v.blocksOccupation.get(g.brd.findBlockInd(leftUpFarP));
        boolean isRightUpFarPointNotOccupied = !g.v.blocksOccupation.get(g.brd.findBlockInd(rightUpFarP));

        // statement conditions
        if(
                isLeftUpFarPointInsideBorders &&
                isLeftUpPointOccupiedByDfds &&
                isLeftUpFarPointNotOccupied
        ) {
            g.v.blocksColors.set(g.brd.findBlockInd(new Point2D.Double(leftUpFarP.x, leftUpFarP.y)), g.v.attackColor);
        }
        if(
                isRightUpFarPointInsideBorders &&
                isRightUpPointOccupiedByDfds &&
                isRightUpFarPointNotOccupied
        ) {
            g.v.blocksColors.set(g.brd.findBlockInd(new Point2D.Double(rightUpFarP.x, rightUpFarP.y)), g.v.attackColor);
        }
    }

    private void checkIfAtksPieceClickedAgain(Point2D.Double clickP, Color chosenBlockColor) {
        // clicked same piece again
        if(chosenBlockColor == g.v.chosenPieceColor) {
            g.brd.clearBoardColors();
            g.v.choosingOwnPiece = true; g.v.choosingMove = false;
        }

        // clicked another atks piece
        if(g.pcs.findFigureInd(clickP, g.v.atksP) != g.v.chosenPieceInd && g.pcs.findFigureInd(clickP, g.v.atksP) != -1) {
            g.brd.clearBoardColors();
            checkIfAtksPieceClicked(clickP);
        }
    }

    private void checkIfAnyMoveMade(Point2D.Double clickP, Color chosenBlockColor) {
        if(
                g.v.blocksColors.get(g.brd.findBlockInd(clickP)) == g.v.moveColor ||
                g.v.blocksColors.get(g.brd.findBlockInd(clickP)) == g.v.attackColor
        ) {
            g.v.chosenBlockInd = g.brd.findBlockInd(clickP);
            g.v.movingSide = g.v.atksP.get(g.v.chosenPieceInd).x > g.v.blocksP.get(g.v.chosenBlockInd).x ? 'L' : 'R';

            double xOffset = g.v.movingSide == 'L' ? -g.v.blockDiameter : g.v.blockDiameter;
            double yOffset = -g.v.blockDiameter;
            g.v.attackedDfdsPieceInd = g.v.dfdsP.indexOf(new Point2D.Double(g.v.atksP.get(g.v.chosenPieceInd).x - xOffset, g.v.atksP.get(g.v.chosenPieceInd).y - yOffset));

            g.v.choosingOwnPiece = false;
            g.v.choosingMove = false;
            g.v.pieceMovingAnimation = true;

            g.brd.clearBoardColors();
        }

        if(g.v.blocksColors.get(g.brd.findBlockInd(clickP)) == g.v.moveColor) {
            checkIfMoveMade(clickP, chosenBlockColor);
        } else if(g.v.blocksColors.get(g.brd.findBlockInd(clickP)) == g.v.attackColor) {
            checkIfAttackMoveMade(clickP, chosenBlockColor);
        }
    }

    private void checkIfMoveMade(Point2D.Double clickP, Color chosenBlockColor) {

    }

    private void checkIfAttackMoveMade(Point2D.Double clickP, Color chosenBlockColor) {
    }

    private void movePiece() {
        if(!g.v.atksP.get(g.v.chosenPieceInd).equals(g.v.blocksP.get(g.v.chosenBlockInd))) {
            g.v.atksP.set(g.v.chosenPieceInd, new Point2D.Double(
                    g.v.atksP.get(g.v.chosenPieceInd).x + (g.v.movingSide == 'L' ? -g.v.movingVel : g.v.movingVel),
                    g.v.atksP.get(g.v.chosenPieceInd).y - g.v.movingVel
            ));
        }else {
            if(g.v.mirroringActiveDelay > 0) { g.v.mirroringActiveDelay--; }
            else {
                if(g.v.attackedDfdsPieceInd != -1) {
                    g.pcs.removePieceFromLists(g.v.attackedDfdsPieceInd);
                }
                g.v.mirroringActiveDelay = g.v.mirroringInactiveDelay;
                g.v.pieceMovingAnimation = false;
                g.v.piecesMirroringAnimation = true;
                computeMirroring();
            }
        }
    }

    private void computeMirroring() {
        clearLists();

        g.v.atksStartingP.addAll(g.v.atksP);
        g.v.dfdsStartingP.addAll(g.v.dfdsP);

        for (int i = 0; i < g.v.atksP.size(); i++) {
            Point2D.Double startP = g.v.blocksP.get(g.brd.findBlockInd(g.v.atksP.get(i)));
            Point2D.Double endP = g.v.blocksP.get(g.v.blocksSum - 1 - g.v.blocksP.indexOf(startP));

            double distance = startP.distance(endP);
            double distanceStep = distance / g.v.mirrorMoveVel;
            double xDistance = Math.abs(startP.x - endP.x);
            double yDistance = Math.abs(startP.y - endP.y);
            double absoluteXStep = xDistance / g.v.mirrorMoveVel;
            double absoluteYStep = yDistance / g.v.mirrorMoveVel;
            double xStep = startP.x > endP.x ? -absoluteXStep : absoluteXStep;
            double yStep = startP.y > endP.y ? -absoluteYStep : absoluteYStep;

            g.v.atksEndP.add(endP);
            g.v.atksMirrorLength.add(distance);
            g.v.atksMirroringStep.add(distanceStep);
            g.v.atksDiagSpeed.add(new Point2D.Double(xStep, yStep));
        }

        for (int i = 0; i < g.v.dfdsP.size(); i++) {
            Point2D.Double startP = g.v.blocksP.get(g.brd.findBlockInd(g.v.dfdsP.get(i)));
            Point2D.Double endP = g.v.blocksP.get(g.v.blocksSum - 1 - g.v.blocksP.indexOf(startP));

            double distance = startP.distance(endP);
            double distanceStep = distance / g.v.mirrorMoveVel;
            double xDistance = Math.abs(startP.x - endP.x);
            double yDistance = Math.abs(startP.y - endP.y);
            double absoluteXStep = xDistance / g.v.mirrorMoveVel;
            double absoluteYStep = yDistance / g.v.mirrorMoveVel;
            double xStep = startP.x > endP.x ? -absoluteXStep : absoluteXStep;
            double yStep = startP.y > endP.y ? -absoluteYStep : absoluteYStep;

            g.v.dfdsEndP.add(endP);
            g.v.dfdsMirrorLength.add(distance);
            g.v.dfdsMirroringStep.add(distanceStep);
            g.v.dfdsDiagSpeed.add(new Point2D.Double(xStep, yStep));
        }
    }

    private void mirrorMove() {
        for (int i = 0; i < g.v.atksP.size(); i++) {
            if(g.v.atksMirrorLength.get(i) > 0) {
                g.v.atksP.set(i, new Point2D.Double(
                        g.v.atksP.get(i).x + g.v.atksDiagSpeed.get(i).x,
                        g.v.atksP.get(i).y + g.v.atksDiagSpeed.get(i).y
                ));
            }
            g.v.atksMirrorLength.set(i, g.v.atksMirrorLength.get(i) - g.v.atksMirroringStep.get(i));
        }

        for (int i = 0; i < g.v.dfdsP.size(); i++) {
            if(g.v.dfdsMirrorLength.get(i) > 0) {
                g.v.dfdsP.set(i, new Point2D.Double(
                        g.v.dfdsP.get(i).x + g.v.dfdsDiagSpeed.get(i).x,
                        g.v.dfdsP.get(i).y + g.v.dfdsDiagSpeed.get(i).y
                ));
            }
            g.v.dfdsMirrorLength.set(i, g.v.dfdsMirrorLength.get(i) - g.v.dfdsMirroringStep.get(i));
        }

        // after the end of mirror moving
        if(g.v.atksMirrorLength.getLast() <= 0) {
            g.v.piecesMirroringAnimation = false;
            g.v.choosingOwnPiece = true;

            g.v.atksP = g.pcs.roundPositions(g.v.atksP);
            g.v.dfdsP = g.pcs.roundPositions(g.v.dfdsP);

            flopProps();
            g.brd.updateAvailableBlocks();
        }
    }

    private void flopProps() {
        if(g.v.turn.equals("Yellow")) { g.v.turn = "Blue"; }
        else if(g.v.turn.equals("Blue")) { g.v.turn = "Yellow"; }

        ArrayList<Point2D.Double> swapListP = new ArrayList<>(g.v.dfdsP);
        g.v.dfdsP = g.v.atksP;
        g.v.atksP = swapListP;
    }

    private void clearLists() {
        g.v.atksStartingP.clear(); g.v.dfdsStartingP.clear();
        g.v.atksEndP.clear(); g.v.dfdsEndP.clear();
        g.v.atksDiagSpeed.clear(); g.v.dfdsDiagSpeed.clear();
        g.v.atksMirrorLength.clear(); g.v.dfdsMirrorLength.clear();
        g.v.atksMirroringStep.clear(); g.v.dfdsMirroringStep.clear();
    }
}
