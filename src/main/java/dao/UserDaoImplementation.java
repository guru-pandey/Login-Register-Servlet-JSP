package dao;

import util.DBUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UserDaoImplementation implements UserDao {                                        // DAO (Data Access Object) classes is normal Java class which contains only database operations related code. It separates database logic from business logic. Usually DAO class contains CRUD operation methods (Create, Read, Update, Delete).

    @Override
    public boolean isValidUser(String userName, String password) {                           // Method to validate whether user exists in database with given username and password.

        String sqlQuery = "SELECT * FROM users where user_name = ? and password = ?";                   // SQL query with placeholders (?) for parameters to prevent SQL Injection and allow dynamic values.

        try(Connection conn = DBUtils.getConnectionObject()) {                                     // Getting Connection "conn" object from DBUtils class and initialize it inside try-with-resource block. So that this "conn" object will be automatically close connection from database after method execution (no need to manually close).

            PreparedStatement pstmt = conn.prepareStatement(sqlQuery);               // Creating PreparedStatement object for executing parameterized SQL query. PreparedStatement is used when query contains dynamic values (user input).
            pstmt.setString(1, userName);                              // Setting value of first parameter (?) in query with userName. Index starts from 1 (not 0) in PreparedStatement.
            pstmt.setString(2, password);                             // Setting value of second parameter (?) in query with password.

            ResultSet rs = pstmt.executeQuery();                                  // Executing SELECT query using executeQuery() method. ResultSet object stores the result returned by database.

            if(rs.next()) {                                   // rs.next() moves cursor to the next row and returns true if row exists. Because in ResultSet cursor/pointer points before the first row so we have to move pointer/cursor one step forward for points pointer/cursor to first row.
                return true;                         // if(rs.result == true), It means user exits with given userName & password (valid user) in database, So we return true.
            }
            else {
                return false;                      // if(rs.result == false), It means user does not exit with given userName & password (invalid user) in database, So we return false.
            }
        }
        catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
            return false;                           // We return false here because suppose if any exception occurs inside try block then try block stop their execution and catch block started execution. So we treat it as invalid user (safe fallback) and return false here.
        }
    }

    @Override
    public boolean addUser(User user) {

        String sqlQuery = "INSERT INTO users (user_name, email, password) values (?, ?, ?)";                  // SQL query with placeholders (?) for parameters to prevent SQL Injection and allow dynamic values.

        try (Connection conn = DBUtils.getConnectionObject()) {                                              // Getting Connection "conn" object from DBUtils class and initialize it inside try-with-resource block. So that this "conn" object will be automatically close connection from database after method execution (no need to manually close).

            PreparedStatement psmt = conn.prepareStatement(sqlQuery);                 // Creating PreparedStatement object for executing parameterized SQL query. PreparedStatement is used when query contains dynamic values (user input).
            psmt.setString(1, user.getUserName());                      // Setting value of first parameter (?) in query with (user.userName). Index starts from 1 (not 0) in PreparedStatement.
            psmt.setString(2, user.getEmail());                         // Setting value of second parameter (?) in query with (user.email).
            psmt.setString(3, user.getPassword());                     // Setting value of third parameter (?) in query with (user.password).

            int result = psmt.executeUpdate();                        // Execute Query using .executeUpdate() method and store rows-affected value into a result variable.

            if (result > 0)                                          // If result > 0, it means user is successfully added into database, So that we return true
                return true;
            else                                                    // If result < 0, it means user is not added into database, So that we return false
                return false;
        }
        catch (SQLException e) {
            System.out.println("Exception: " + e.getMessage());
            return false;                                           // We return false here because suppose if any exception occurs inside try block (e.g. user_name already exists or something else), then try block stop their execution and catch block started execution. So we treat it as user does not registtered (safe fallback) and return false here.
        }
    }
}
