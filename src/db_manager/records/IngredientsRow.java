package db_manager.records;

public record IngredientsRow(int id, String name, double calories, double protein,
                             double carbs, ServingSizeType sizeType, float serving_size) {
}
