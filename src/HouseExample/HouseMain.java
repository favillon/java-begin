package HouseExample;

import java.util.Arrays;

public class HouseMain {
    public static void main(String[] args) {
        House myHouse = new House();
        myHouse. setDoors(3);
        myHouse.setWindows(5);
        myHouse.setSize(120.5);

        System.out.println("Number of doors: " + myHouse.getDoors());
        System.out.println("Number of windows: " + myHouse.getWindows());
        System.out.println("Size of the house: " + myHouse.getSize() + " square meters");

        myHouse.openDoor();

        double area = myHouse.calculateArea();
        System.out.println("Calculated area of the house: " + area + " square meters");

        System.out.println("-----------------------------");
        System.out.println("New House using parameterized constructor:");
        System.out.println("-----------------------------");
        House myHouseTwo = new House(6 , 10, 241);


        System.out.println("Number of doors: " + myHouseTwo.getWindows());
        System.out.println("Number of windows: " + myHouseTwo.getDoors());
        System.out.println("Size of the house: " + myHouseTwo.getSize() + " square meters");

        myHouseTwo.openDoor();

        double areaTwo = myHouseTwo.calculateArea();
        System.out.println("Calculated area of the house: " + areaTwo + " square meters");
    }
}
