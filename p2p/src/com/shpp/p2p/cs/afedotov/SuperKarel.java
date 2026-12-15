package com.shpp.p2p.cs.afedotov;

import com.shpp.karel.*;

public class SuperKarel extends KarelTheRobot {

    public void turnRight() throws Exception {
        turnLeft();
        turnLeft();
        turnLeft();
    }

    public void turnAround() throws Exception {
        turnLeft();
        turnLeft();
    }


    public void moveForwardFourTimes() throws Exception {
        move();
        move();
        move();
        move();
    }

}