package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db?useUnicode=true&characterEncoding=UTF-8&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // ضع كلمة المرور لو عندك

    public static Connection getConnection() {
      try {
    Class.forName("com.mysql.cj.jdbc.Driver"); // ✅
    return DriverManager.getConnection(URL, USER, PASSWORD);
} catch (SQLException | ClassNotFoundException e) {
    e.printStackTrace();
    return null;
}

    }
}
