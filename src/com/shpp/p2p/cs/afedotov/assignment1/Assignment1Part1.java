package com.shpp.p2p.cs.afedotov.assignment1;

public class Assignment1Part1 extends SuperKarel {
    /**
     * Repairs damaged columns by filling them with beepers.
     */
    @Override
    public void run() throws Exception {
        while (frontIsClear()) {
            turnLeftAndFillColumnWithBeepers();
            moveDownColumnAndTurnLeft();
            moveForwardFourTimes();
        }
        turnLeftAndFillColumnWithBeepers();
        moveDownColumnAndTurnLeft();
    }

    /**
     * Turns left and moves up to the wall, filling empty cells with beepers.
     */
    private void turnLeftAndFillColumnWithBeepers() throws Exception {
        turnLeft();
        while (frontIsClear()) {
            putBeeperIfNoPresent();
            move();
        }
        putBeeperIfNoPresent();
    }

    /**
     * Checks whether the current cell has a beeper and places one if it is missing.
     */
    private void putBeeperIfNoPresent() throws Exception {
        if (noBeepersPresent()) {
            putBeeper();
        }
    }

    /**
     * Moves Karel forward four steps.
     */
    public void moveForwardFourTimes() throws Exception {
        for (int i = 0; i < 4; i++) {
            move();
        }
    }
}