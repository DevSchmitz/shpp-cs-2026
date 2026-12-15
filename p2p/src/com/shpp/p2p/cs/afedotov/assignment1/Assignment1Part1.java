package com.shpp.p2p.cs.afedotov.assignment1;

import com.shpp.p2p.cs.afedotov.SuperKarel;

public class Assignment1Part1 extends SuperKarel {

    @Override
    public void run() throws Exception {
        processAllColumns();
    }

    /*
     Метод визначає ширину світу одиночний чи широкий та заповнює біперами всі стовпці.
    */
    private void processAllColumns() throws Exception {
        if (frontIsClear()) {
            while (frontIsClear()) {
                fillColumnWithBeepers();
                moveForwardFourTimes();
            }
            if (frontIsBlocked()) {
                fillColumnWithBeepers();
            }
        } else {
            fillColumnWithBeepers();
        }

    }

    /*
      Метод для заповнення колони біперами
     */
    private void fillColumnWithBeepers() throws Exception {
        turnLeft();
        fillColumnUp();
        turnAround();
        moveToWallAndTurnLeft();
    }

    /*
      Перевіряє, чи є біпер на поточній клітинці, і кладе його якщо він відсутній.
    */
    private void putBeeperIfMissing() throws Exception {
        if (noBeepersPresent()) {
            putBeeper();
        }
    }

    /*
    Рухається вгору по стовпцю до стіни, заповнюючи кожну порожню клітинку біпером
    */
    private void fillColumnUp() throws Exception {
        while (frontIsClear()) {
            putBeeperIfMissing();
            move();
        }
        putBeeperIfMissing();
    }

    /*
    Спускається вниз по стовпцю до стіни та повертає ліворуч
    */
    private void moveToWallAndTurnLeft() throws Exception {
        while (frontIsClear()) {
            move();
        }
        turnLeft();
    }

}