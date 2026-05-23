package db_manager.records;

import java.util.List;

public record FoodsRow(int id, String name, List<Integer> ingredients_ids) {
}
