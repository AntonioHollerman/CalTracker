package db_manager;

import java.sql.Connection;

public class DbManager {
    protected final Connection conn;

    protected DbManager(Connection conn) {
        this.conn = conn;
    }

    public void createTables(){

    }
}
