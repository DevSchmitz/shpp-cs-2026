package com.shpp.p2p.cs.afedotov.assignment1;

import com.shpp.p2p.cs.afedotov.SuperKarel;

public class Assignment1Part2 extends SuperKarel {

    @Override
    public void run() throws Exception {
        findCenter();
        putBeeper();
    }

    /*
     Знаходження центру за допомогою рекурсії
    */
    private void findCenter() throws Exception {
        if (frontIsClear()) {
            move();
            if (frontIsClear()) {
                move();
            }
        } else {
            turnAround();
            return;
        }

        findCenter();
        move();
    }
}