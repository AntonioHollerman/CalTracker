package app;

import java.util.ArrayList;
import java.util.Scanner;

public class FoodGroup {
    public String name;
    public ArrayList<GroupItem> foodItems;
    private final Scanner _scanner = new Scanner(System.in);

    public FoodGroup(String name, ArrayList<GroupItem> foodItems){
        this.name = name;
        this.foodItems = foodItems;
    }
}
