package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String url = "jdbc:postgresql://localhost:5432/employee_management";

    private static final String username = "postgres";

    private static final String pass = "0000";

    // database connection method
    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(url, username, pass);

            //System.out.println("Database Connected Successfully.");

        } catch (SQLException e) {

            System.out.println("Connection Failed.");

            e.printStackTrace();

        }

        return con;

    }

}