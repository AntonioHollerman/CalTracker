package db_manager.db;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteManager extends DbManager{
    private static final Path dbPath = Path.of("data.db").toAbsolutePath();

    protected SQLiteManager() throws SQLException {
        super(DriverManager.getConnection("jdbc:sqlite:" + dbPath));

        boolean dbExists = Files.exists(dbPath);

        if (dbExists){
            createTables();
        } else {
            throw new SQLException("Database does not exist");
        }
    }
}
