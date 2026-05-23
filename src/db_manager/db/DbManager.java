package db_manager.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class DbManager {
    protected final Connection conn;

    protected DbManager(Connection conn) {
        this.conn = conn;
    }

    public void createTables(){
        String tables = """
                CREATE TABLE IF NOT EXISTS ingredients(
                    id INTEGER PRIMARY KEY,
                    name TEXT,
                    calories REAL,
                    protein REAL,
                    carbs REAL,
                    serving_type INT,
                    serving_size float
                );
                
                CREATE TABLE IF NOT EXISTS foods(
                    id INTEGER PRIMARY KEY,
                    name TEXT,
                    ingredient_ids TEXT
                );
                
                CREATE TABLE IF NOT EXISTS food_stored(
                    name TEXT,
                    total_servings INTEGER,
                    servings_left INTEGER,
                    total_calories REAL,
                    total_protein REAL,
                    total_carbs REAL
                );
                
                CREATE TABLE IF NOT EXISTS daily_stats(
                    date_ DATE,
                    calories float,
                    protein float,
                    carbs float,
                    weight_lb float
                );""";

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(tables);
        } catch (SQLException e){
            throw new RuntimeException("Failed to create tables", e);
        }
    }
}
