package Core;

import java.util.ArrayList;
import java.util.List;
public class Config {
    public static ArrayList<String> membersName = new ArrayList<>(List.of("father", "mother", "boy1", "boy2", "girl1", "girl2", "thief", "police", "boat"));
    public static int itemsCount = 9;
    public static int passengerCount = itemsCount - 1;
    public static int fatherIndex = 0;
    public static int motherIndex = 1;
    public static int boy1Index = 2;
    public static int boy2Index = 3;
    public static int girl1Index = 4;
    public static int girl2Index = 5;
    public static int thiefIndex = 6;
    public static int policeIndex = 7;
    public static int boatIndex = 8;
    public static int goalNumber= (int) (Math.pow(2, itemsCount))- 1;


}
