public class Elevator {
    private int currentFloor = 1;
    private int minFloor;
    private int maxFloor;


    public Elevator(int minFloor, int maxFloor) {
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
    }

    public void moveUp() {
        currentFloor = currentFloor < maxFloor ?
                currentFloor + 1 : currentFloor;
    }

    public void moveDown() {
        currentFloor = currentFloor >minFloor ?
                currentFloor - 1 : currentFloor;
    }

    public void move(int floor) {
        if (floor < minFloor || floor > maxFloor) {
            System.out.println("Ошибка: " + floor +
                    "-й этаж недоступен. Выберите другой этаж.");
            return;
        }

        while (currentFloor > floor) {
            moveDown();
            System.out.println(currentFloor); //can be deleted, shows progress
        }

        while (currentFloor < floor) {
            moveUp();
            System.out.println(currentFloor); //can be deleted, shows progress
        }
        System.out.println("Добро пожаловать!");
    }

    public int getCurrentFloor() {
        return currentFloor;
    }


}
