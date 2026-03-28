package util;

import java.sql.*;               // Step 1: import package

// This class is only used for getting Connection object. We make this class public so that we can use this class in entire project when we need Connection object.
public class DBUtils {

    static Connection conn;                            // Because we use this conn object in static method, So that we have to make this Connection conn instance object as static

    public static Connection getConnectionObject() {

        String url = "jdbc:postgresql://localhost:5432/user_db";
        String user = "postgres";
        String password = "0000";

        try {
            Class.forName("org.postgresql.Driver");               // Step 2: Load & Register Driver class

            conn = DriverManager.getConnection(url, user, password);        // Step 3: Creating Connection object using DriverManager.getConnection() method
        }
        catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: " + e.getMessage());
        }
        catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }

        return conn;                     // Return static Connection object "conn"
    }
    
}
