public class Assignment1Part2 extends SuperKarel {
    @Override
    public void run() throws Exception {
        findCenter();
        putBeeper();
    }

    /*
    Метод для знаходження центру за допомогою рекурсії
    */
    private void findCenter() throws Exception {
        if(frontIsClear()){
            move();
            if (frontIsClear()){
                move();
            }
        }
        else {
            turnAround();
            return;
        }

        findCenter();
        move();
    }
}