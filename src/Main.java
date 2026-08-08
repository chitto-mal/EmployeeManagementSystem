

import database.DBConnection;
import menu.MainMenu;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Connection connection = DBConnection.getConnection();
        MainMenu menu = new MainMenu();
        menu.start();


        if (connection != null) {

            //System.out.println("Connection Test Passed.");

            try {
                connection.close();
                //System.out.println("Connection Closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else {

           // System.out.println("Connection Test Failed.");

        }


    }

}

