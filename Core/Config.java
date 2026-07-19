package Core;

import java.util.ArrayList;
import java.util.List;
public class Config {
    public static final ArrayList<String> itemNames = new ArrayList<>(List.of("father", "mother", "boy1", "boy2", "girl1", "girl2", "thief", "police", "boat"));
    public static final int itemsCount = 9;
    public static final int passengerCount = itemsCount - 1;
    public static final int fatherIndex = 0;
    public static final int motherIndex = 1;
    public static final int boy1Index = 2;
    public static final int boy2Index = 3;
    public static final int girl1Index = 4;
    public static final int girl2Index = 5;
    public static final int thiefIndex = 6;
    public static final int policeIndex = 7;
    public static final int boatIndex = 8;
    public static final int goalNumber= (int) (Math.pow(2, itemsCount))- 1;

}