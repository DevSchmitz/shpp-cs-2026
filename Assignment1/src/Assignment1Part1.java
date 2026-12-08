public class Assignment1Part1 extends SuperKarel{
    @Override
    public void run() throws Exception {
        repairAllColumns();
    }

    private void repairAllColumns() throws Exception{
            if (frontIsClear()){
                turnLeft();
                while (frontIsClear()){
                    moveUpIfFrontIsClear();
                }
            }

    }

    private void putBeeperIfMissing() throws Exception{
            if (noBeepersPresent()){
                putBeeper();
            }
    }

    private void moveUpIfFrontIsClear() throws Exception{
            while (frontIsClear()){
                move();
                putBeeperIfMissing();
            }
            turnRight();
            moveForward();

    }





}