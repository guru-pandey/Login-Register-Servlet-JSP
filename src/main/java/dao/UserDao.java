package dao;

// This is DAO interface (Data Access Object interface).
// In industry standard practice, we first create DAO interface to define database operation methods (only method declarations, no implementation).
// This helps to achieve abstraction (we hide implementation details from user of this interface).
// It also helps in loose coupling because any class can implement this interface and provide its own database logic.
// Later we create implementation class (like UserDaoImplementation) where we write actual JDBC/Database code for these methods.
// So interface defines "what to do" and implementation class defines "how to do".
public interface UserDao {

    boolean isValidUser(String userName, String password);                     // Method declaration to check whether user exists in database or not with given username and password. This method will be implemented in UserDaoImplementation class. Return type is boolean: true  -> if user exists (valid user), false -> if user does not exist (invalid user). This method is generally used in Login functionality to validate user credentials.

    boolean addUser(User user);                                          // Method declaration to add new user in Database. This method will be implemented in UserDaoImplementation class. Return type is boolean: true  -> if user successfully registered or added in database, false -> if user did not register.
}
