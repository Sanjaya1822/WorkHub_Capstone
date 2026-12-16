
package test;

import util.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

    public static void main(String[] args) {

        try {
            Connection connection =
                    DBConnection.getConnection();

            if (connection != null && !connection.isClosed()) {
                System.out.println("Connection test PASSED!");
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println("Connection test FAILED!");
            e.printStackTrace();
        }
    }
}
