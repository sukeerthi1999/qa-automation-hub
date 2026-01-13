package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBUtils {

    public static ResultSet executeQuery(String query) {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "testuser",
                    "testpass"
            );

            Statement stmt = con.createStatement();
            return stmt.executeQuery(query);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
