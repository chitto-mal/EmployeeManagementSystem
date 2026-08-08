package database;

import model.Employee;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import java.util.ArrayList;
import model.Employee;

public class EmployeeDatabase {

    public boolean addEmployee(Employee employee) {

        String query = "INSERT INTO employees(first_name, last_name, email, phone, salary, joining_date, department_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setString(3, employee.getEmail());
            preparedStatement.setString(4, employee.getPhone());
            preparedStatement.setDouble(5, employee.getSalary());
            preparedStatement.setDate(6, Date.valueOf(employee.getJoiningDate()));
            preparedStatement.setInt(7, employee.getDepartmentId());

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }

    public ArrayList<Employee> viewEmployees() {

        ArrayList<Employee> employeeList = new ArrayList<>();

        String query =
                "SELECT e.employee_id, " +
                        "e.first_name, " +
                        "e.last_name, " +
                        "e.email, " +
                        "e.phone, " +
                        "e.salary, " +
                        "e.joining_date, " +
                        "e.department_id, " +
                        "d.department_name " +
                        "FROM employees e " +
                        "JOIN departments d " +
                        "ON e.department_id = d.department_id " +
                        "ORDER BY e.employee_id";

        try (

                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ResultSet resultSet = preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setFirstName(resultSet.getString("first_name"));
                employee.setLastName(resultSet.getString("last_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setPhone(resultSet.getString("phone"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setJoiningDate(resultSet.getString("joining_date"));
                employee.setDepartmentId(resultSet.getInt("department_id"));
                employee.setDepartmentName(resultSet.getString("department_name"));

                employeeList.add(employee);

            }

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return employeeList;

    }
    public boolean updateEmployee(Employee employee) {

        String query = "UPDATE employees SET first_name = ?, last_name = ?, email = ?, phone = ?, salary = ?, joining_date = ?, department_id = ? WHERE employee_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setString(1, employee.getFirstName());
            preparedStatement.setString(2, employee.getLastName());
            preparedStatement.setString(3, employee.getEmail());
            preparedStatement.setString(4, employee.getPhone());
            preparedStatement.setDouble(5, employee.getSalary());
            preparedStatement.setDate(6, java.sql.Date.valueOf(employee.getJoiningDate()));
            preparedStatement.setInt(7, employee.getDepartmentId());
            preparedStatement.setInt(8, employee.getEmployeeId());

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }

    public boolean deleteEmployee(int employeeId) {

        String query = "DELETE FROM employees WHERE employee_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setInt(1, employeeId);

            int rowsAffected = preparedStatement.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return false;

    }

    public Employee searchEmployeeById(int employeeId) {

        String query =
                "SELECT e.employee_id, e.first_name, e.last_name, e.email, e.phone, e.salary, e.joining_date, d.department_name " +
                        "FROM employees e " +
                        "JOIN departments d ON e.department_id = d.department_id " +
                        "WHERE e.employee_id = ?";

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)
        ) {

            preparedStatement.setInt(1, employeeId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setFirstName(resultSet.getString("first_name"));
                employee.setLastName(resultSet.getString("last_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setPhone(resultSet.getString("phone"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setJoiningDate(resultSet.getString("joining_date"));
                employee.setDepartmentName(resultSet.getString("department_name"));

                return employee;

            }

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return null;

    }
    public ArrayList<Employee> searchEmployeeByName(String name) {

        ArrayList<Employee> employeeList = new ArrayList<>();

        String query =
                "SELECT e.employee_id, e.first_name, e.last_name, e.email, e.phone, e.salary, e.joining_date, d.department_name " +
                        "FROM employees e " +
                        "JOIN departments d ON e.department_id = d.department_id " +
                        "WHERE LOWER(e.first_name) LIKE LOWER(?) OR LOWER(e.last_name) LIKE LOWER(?)";

        try (

                Connection connection = DBConnection.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(query)

        ) {

            preparedStatement.setString(1, "%" + name + "%");
            preparedStatement.setString(2, "%" + name + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {

                Employee employee = new Employee();

                employee.setEmployeeId(resultSet.getInt("employee_id"));
                employee.setFirstName(resultSet.getString("first_name"));
                employee.setLastName(resultSet.getString("last_name"));
                employee.setEmail(resultSet.getString("email"));
                employee.setPhone(resultSet.getString("phone"));
                employee.setSalary(resultSet.getDouble("salary"));
                employee.setJoiningDate(resultSet.getString("joining_date"));
                employee.setDepartmentName(resultSet.getString("department_name"));

                employeeList.add(employee);

            }

        } catch (SQLException e) {

            System.out.println("Database Error : " + e.getMessage());

        }

        return employeeList;

    }

}
