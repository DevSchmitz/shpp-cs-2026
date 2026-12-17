package com.shpp.p2p.cs.afedotov.assignment1;

public class Assignment1Part3 extends SuperKarel {
    /**
     * Fills any world with beepers in a checkerboard pattern.
     */
    @Override
    public void run() throws Exception {
        if (frontIsBlocked()) { // World width is 1 1xN or 1x1
            turnLeft();
            putBeepersOnOddSteps();
        } else { // World height is 1 Nx1
            turnLeft();
            if (frontIsBlocked()) {
                turnRight();
                putBeepersOnOddSteps();
            } else { // Standard 2D world at least 2x2
                while (frontIsClear()) {
                    putBeepersOnOddSteps();
                    goToNextColumn();
                    if (frontIsClear()) {
                        putBeepersOnEvenSteps();
                        goToNextColumn();
                    }
                }
            }
        }
    }

    /**
     * Moves down to the bottom of the column, turns left,
     * steps into the next column, and turns left to face north.
     */
    private void goToNextColumn() throws Exception {
        moveDownColumnAndTurnLeft();
        moveForwardOnceAndTurnLeft();
    }

    /**
     * Moves forward to the wall, placing beepers on odd positions.
     */
    private void putBeepersOnOddSteps() throws Exception {
        putBeeper();
        while (frontIsClear()) {
            move();
            if (frontIsClear()) {
                move();
                putBeeper();
            }
        }

    }

    /**
     * Moves forward to the wall, placing beepers on even positions.
     */
    private void putBeepersOnEvenSteps() throws Exception {
        while (frontIsClear()) {
            move();
            putBeeper();
            if (frontIsClear()) {
                move();
            }
        }

    }

    /**
     * Takes one step forward and turns left if the path is clear.
     */
    private void moveForwardOnceAndTurnLeft() throws Exception {
        if (frontIsClear()) {
            move();
            turnLeft();
        }
    }

}