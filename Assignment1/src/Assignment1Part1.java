public class Assignment1Part1 extends SuperKarel{
    @Override
    public void run() throws Exception {
        while (frontIsClear()){
            initialPositionCheck();
            moveAndPickBeeper();
            turnLeftAndMove();
        }

    }

    private void initialPositionCheck() throws Exception{
            turnLeft();
    }

    private void moveAndPickBeeper() throws Exception {
        while (frontIsClear()){
            if(beepersPresent()){
                move();
            }else {
                putBeeper();
                move();
            }
        }
    }

    private void turnLeftAndMove() throws Exception{
        turnRight();
        moveForward();
    }

}