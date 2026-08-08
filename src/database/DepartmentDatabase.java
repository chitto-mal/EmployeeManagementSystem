package database;

import model.Department;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DepartmentDatabase {

    public boolean addDepartment(Department department) {

        String query = "INSERT INTO departments(department_name, location) VALUES (?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setString(1, department.getDepartmentName());
            preparedStatement.setString(2, department.getLocation());

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;
    }
    public ArrayList<Department> viewDepartments() {

        ArrayList<Department> departmentList = new ArrayList<>();

        String query = "SELECT * FROM departments";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()
        ) {

            while (resultSet.next()) {

                Department department = new Department();

                department.setDepartmentId(resultSet.getInt("department_id"));
                department.setDepartmentName(resultSet.getString("department_name"));
                department.setLocation(resultSet.getString("location"));

                departmentList.add(department);

            }

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return departmentList;

    }

    public boolean updateDepartment(Department department) {

        String query = "UPDATE departments SET department_name = ?, location = ? WHERE department_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setString(1, department.getDepartmentName());
            preparedStatement.setString(2, department.getLocation());
            preparedStatement.setInt(3, department.getDepartmentId());

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }
    public boolean deleteDepartment(int departmentId) {

        String query = "DELETE FROM departments WHERE department_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setInt(1, departmentId);

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }

}