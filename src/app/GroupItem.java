package app;

public class GroupItem {
    String name;
    double calories;
    double protein;
    double carbs;
    double servingSize;
    ServingSizeType servingSizeType;

    public GroupItem(String name, double calories, double protein, double carbs, double servingSize, ServingSizeType servingSizeType) {
        this.name = name;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.servingSize = servingSize;
        this.servingSizeType = servingSizeType;
    }

    public  MacrosEaten eat(double amountAte){
        double servings = amountAte / servingSize;
        return new MacrosEaten(calories * servings, protein * servings, carbs * servings);
    }
}
