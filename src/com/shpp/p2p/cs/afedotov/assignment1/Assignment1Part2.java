package com.shpp.p2p.cs.afedotov.assignment1;

public class Assignment1Part2 extends SuperKarel {
    /**
     * Finds the center of the line and places a beeper there.
     */
    @Override
    public void run() throws Exception {
        findCenter();
        putBeeper();
        if (frontIsClear()) {
            move();
        }
    }

    /**
     * Finds the center of the line using recursion:
     * takes two steps forward, and on the way back after turning around at the wall
     * takes one step backward per call.
     */
    private void findCenter() throws Exception {
        if (frontIsClear()) {
            move();
        }
        if (frontIsClear()) {
            move();
            findCenter();
            move();
        } else {
            turnAround();
        }
    }
}