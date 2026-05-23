module CalTracker {
    requires java.sql;
    requires org.slf4j.simple;
    requires org.slf4j;


    exports app;
    exports db_manager.records;
}