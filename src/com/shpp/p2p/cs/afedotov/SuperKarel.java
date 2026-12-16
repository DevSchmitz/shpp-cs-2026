package com.shpp.p2p.cs.afedotov;

import com.shpp.karel.*;

public class SuperKarel extends KarelTheRobot {

    public void turnRight() throws Exception {
        for (int i = 1; i <= 3;i++){
            turnLeft();
        }
    }

    public void turnAround() throws Exception {
        for (int i = 1; i <= 2;i++){
            turnLeft();
        }
    }


    public void moveForwardFourTimes() throws Exception {
        for(int i = 1;i <= 4;i++){
            move();
        }
    }

}