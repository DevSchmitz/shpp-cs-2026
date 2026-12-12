    public class Assignment1Part3 extends SuperKarel {

        @Override
        public void run() throws Exception {
            placeBeepersInCheckerboard();
        }

        /*
         * Заповнює все ігрове поле біперами в шаховому порядку
         * Працює на сітках будь-якого розміру
         */
        private void  placeBeepersInCheckerboard() throws Exception{
            turnLeft();
            if(frontIsClear()){
                while (frontIsClear()){
                    putBeepersOnOddSteps();
                    returnToBottomAndMoveToNextColumn();
                    if (frontIsClear()){
                        putBeepersOnEvenSteps();
                        returnToBottomAndMoveToNextColumn();
                    }

                }
            }else {
                turnRight();
                if (frontIsBlocked()){
                    putBeeper();
                }
                putBeepersOnOddSteps();
            }
        }
        /*
         * Йде вперед до стіни та ставить біпери на непарних позиціях
         */
        private void putBeepersOnOddSteps() throws Exception{
            while (frontIsClear()){
                putBeeper();
                if (frontIsClear()){
                    move();
                    if (frontIsClear()){
                        move();
                        if (frontIsBlocked()){
                            putBeeper();
                        }

                    }
                }
            }

        }
        /*
         *  Йде вперед до стіни до стіни та ставить біпери на парних позиціях
         */
        private void putBeepersOnEvenSteps() throws Exception{
            while (frontIsClear()){
                move();
                putBeeper();
                if (frontIsClear()){
                    move();
                }
            }

        }
        /*
         * Повертає робота в самий низ поточної колонки
         * та переводить його на наступну колонку праворуч, розвертаючи вгору
         */
        private void returnToBottomAndMoveToNextColumn() throws Exception{
                turnAround();
                while (frontIsClear()){
                    move();
                }
                turnLeft();
                if (frontIsClear()){
                    move();
                    turnLeft();
                }
        }

    }