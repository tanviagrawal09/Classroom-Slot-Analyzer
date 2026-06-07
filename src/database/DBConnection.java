package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3307/timetabledb";
        String user = "root";
        String password = "mishika@1234";

        return DriverManager.getConnection(url, user, password);
    }
}