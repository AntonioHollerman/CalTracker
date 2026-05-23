package db_manager.records;

public record FoodsStoredRow(String name, int total_servings, int servings_left,
                             double total_calories, double total_protein, double total_carbs) {
}
