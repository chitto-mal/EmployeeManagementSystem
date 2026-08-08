package menu;

import java.util.ArrayList;
import database.EmployeeDatabase;
import model.Employee;
import database.UserDatabase;
import database.DepartmentDatabase;
import model.Department;
import java.util.Scanner;

public class MainMenu {

    Scanner sc = new Scanner(System.in);

    DepartmentDatabase departmentDatabase = new DepartmentDatabase();

    UserDatabase userDatabase = new UserDatabase();

    EmployeeDatabase employeeDatabase = new EmployeeDatabase();

    public void start() {

        boolean status = login();

        if (status) {

            showMainMenu();

        } else {

            System.out.println("Program Terminated.");

        }

    }

    public boolean login() {

        int attempts = 3;

        while (attempts > 0) {

            System.out.println("\n========== LOGIN ==========");

            System.out.print("Username : ");
            String username = sc.nextLine();

            System.out.print("Password : ");
            String password = sc.nextLine();

            boolean status = userDatabase.login(username, password);

            if (status) {

                System.out.println("\nLogin Successful!\n");

                return true;

            }

            attempts--;

            if (attempts > 0) {

                System.out.println("\nInvalid Username or Password.");
                System.out.println("Remaining Attempts : " + attempts);

            } else {

                System.out.println("\nMaximum Login Attempts Reached.");

            }

        }

        return false;

    }

    public void showMainMenu() {

        while (true) {

            System.out.println("\n======================================");
            System.out.println("     EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Department Management");
            System.out.println("2. Employee Management");
            System.out.println("3. Reports");
            System.out.println("4. Logout");
            System.out.println("5. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    departmentMenu();
                    break;

                case 2:

                    employeeMenu();
                    break;

                case 3:

                    System.out.println("\nReports Module Coming Soon.");
                    break;

                case 4:

                    System.out.println("\nLogging Out...\n");

                    start();

                    return;

                case 5:

                    System.out.println("\nThank You For Using Employee Management System.");

                    System.exit(0);

                default:

                    System.out.println("\nInvalid Choice.");

            }

        }

    }

    public void departmentMenu() {

        while (true) {

            System.out.println("\n========== DEPARTMENT MENU ==========");

            System.out.println("1. Add Department");
            System.out.println("2. View Departments");
            System.out.println("3. Update Department");
            System.out.println("4. Delete Department");
            System.out.println("5. Back");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    addDepartment();
                    break;

                case 2:

                    viewDepartments();
                    break;

                case 3:

                    updateDepartment();
                    break;

                case 4:

                    deleteDepartment();
                    break;

                case 5:

                    return;

                default:

                    System.out.println("\nInvalid Choice.");

            }

        }

    }

    public void addDepartment() {

        System.out.println("\n========== ADD DEPARTMENT ==========");

        System.out.print("Department Name : ");
        String departmentName = sc.nextLine();

        System.out.print("Location : ");
        String location = sc.nextLine();

        Department department = new Department();

        department.setDepartmentName(departmentName);
        department.setLocation(location);

        boolean status = departmentDatabase.addDepartment(department);

        if (status) {

            System.out.println("\nDepartment Added Successfully.");

        } else {

            System.out.println("\nFailed To Add Department.");

        }

    }

    public void viewDepartments() {

        ArrayList<Department> departmentList =
                departmentDatabase.viewDepartments();

        if (departmentList.isEmpty()) {

            System.out.println("\nNo Departments Found.");

            return;

        }

        System.out.println("\n======================================================");
        System.out.printf("%-10s %-25s %-20s%n",
                "ID",
                "Department",
                "Location");
        System.out.println("======================================================");

        for (Department department : departmentList) {

            System.out.printf("%-10d %-25s %-20s%n",
                    department.getDepartmentId(),
                    department.getDepartmentName(),
                    department.getLocation());

        }

        System.out.println("======================================================");

    }

    public void updateDepartment() {

        System.out.println("\n========== UPDATE DEPARTMENT ==========");

        viewDepartments();

        System.out.print("\nEnter Department ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Department Name : ");
        String name = sc.nextLine();

        System.out.print("Enter New Location : ");
        String location = sc.nextLine();

        Department department = new Department();

        department.setDepartmentId(id);
        department.setDepartmentName(name);
        department.setLocation(location);

        boolean status = departmentDatabase.updateDepartment(department);

        if (status) {

            System.out.println("\nDepartment Updated Successfully.");

        } else {

            System.out.println("\nDepartment ID Not Found.");

        }

    }

    public void deleteDepartment() {

        System.out.println("\n========== DELETE DEPARTMENT ==========");

        viewDepartments();

        System.out.print("\nEnter Department ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Are you sure? (Y/N) : ");
        String choice = sc.nextLine();

        if (!choice.equalsIgnoreCase("Y")) {

            System.out.println("\nDelete Cancelled.");

            return;

        }

        boolean status = departmentDatabase.deleteDepartment(id);

        if (status) {

            System.out.println("\nDepartment Deleted Successfully.");

        } else {

            System.out.println("\nDepartment ID Not Found.");

        }

    }

    public void employeeMenu() {

        while (true) {

            System.out.println("\n========== EMPLOYEE MENU ==========");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Search Employee");
            System.out.println("6. Back");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    addEmployee();
                    break;

                case 2:

                    viewEmployees();
                    break;

                case 3:

                    updateEmployee();
                    break;

                case 4:

                    deleteEmployee();
                    break;

                case 5:

                    searchEmployee();
                    break;

                case 6:

                    return;

                default:

                    System.out.println("\nInvalid Choice.");

            }

        }

    }

    public void addEmployee() {

        System.out.println("\n========== ADD EMPLOYEE ==========");

        System.out.println("\nAvailable Departments");

        viewDepartments();

        Employee employee = new Employee();

        System.out.print("\nFirst Name : ");
        employee.setFirstName(sc.nextLine());

        System.out.print("Last Name : ");
        employee.setLastName(sc.nextLine());

        System.out.print("Email : ");
        employee.setEmail(sc.nextLine());

        System.out.print("Phone : ");
        employee.setPhone(sc.nextLine());

        System.out.print("Salary : ");
        employee.setSalary(sc.nextDouble());

        sc.nextLine();

        System.out.print("Joining Date (YYYY-MM-DD) : ");
        employee.setJoiningDate(sc.nextLine());

        System.out.print("Department ID : ");
        employee.setDepartmentId(sc.nextInt());

        sc.nextLine();

        boolean status = employeeDatabase.addEmployee(employee);

        if (status) {

            System.out.println("\n==================================");
            System.out.println("Employee Added Successfully!");
            System.out.println("==================================");

        } else {

            System.out.println("\nFailed To Add Employee.");

        }

    }

    public void viewEmployees() {

        ArrayList<Employee> employeeList = employeeDatabase.viewEmployees();

        if (employeeList.isEmpty()) {

            System.out.println("\nNo Employees Found.");
            return;

        }

        System.out.println("\n==============================================================================================================================");

        System.out.printf("%-5s %-20s %-30s %-15s %-12s %-15s %-20s%n",
                "ID",
                "Name",
                "Email",
                "Phone",
                "Salary",
                "Joining Date",
                "Department");

        System.out.println("==============================================================================================================================");

        for (Employee employee : employeeList) {

            System.out.printf("%-5d %-20s %-30s %-15s %-12.2f %-15s %-20s%n",

                    employee.getEmployeeId(),

                    employee.getFirstName() + " " + employee.getLastName(),

                    employee.getEmail(),

                    employee.getPhone(),

                    employee.getSalary(),

                    employee.getJoiningDate(),

                    employee.getDepartmentName()

            );

        }

        System.out.println("==============================================================================================================================");

    }

    public void updateEmployee() {

        System.out.println("\n========== UPDATE EMPLOYEE ==========");

        viewEmployees();

        Employee employee = new Employee();

        System.out.print("\nEnter Employee ID : ");
        employee.setEmployeeId(sc.nextInt());
        sc.nextLine();

        System.out.print("First Name : ");
        employee.setFirstName(sc.nextLine());

        System.out.print("Last Name : ");
        employee.setLastName(sc.nextLine());

        System.out.print("Email : ");
        employee.setEmail(sc.nextLine());

        System.out.print("Phone : ");
        employee.setPhone(sc.nextLine());

        System.out.print("Salary : ");
        employee.setSalary(sc.nextDouble());
        sc.nextLine();

        System.out.print("Joining Date (YYYY-MM-DD) : ");
        employee.setJoiningDate(sc.nextLine());

        System.out.println("\nAvailable Departments");

        viewDepartments();

        System.out.print("\nDepartment ID : ");
        employee.setDepartmentId(sc.nextInt());
        sc.nextLine();

        boolean status = employeeDatabase.updateEmployee(employee);

        if (status) {

            System.out.println("\n==================================");
            System.out.println("Employee Updated Successfully!");
            System.out.println("==================================");

        } else {

            System.out.println("\nEmployee ID Not Found.");

        }

    }

    public void deleteEmployee() {

        System.out.println("\n========== DELETE EMPLOYEE ==========");

        viewEmployees();

        System.out.print("\nEnter Employee ID : ");
        int employeeId = sc.nextInt();
        sc.nextLine();

        System.out.print("Are you sure you want to delete this employee? (Y/N): ");
        String choice = sc.nextLine();

        if (!choice.equalsIgnoreCase("Y")) {

            System.out.println("\nDelete Cancelled.");
            return;

        }

        boolean status = employeeDatabase.deleteEmployee(employeeId);

        if (status) {

            System.out.println("\n==================================");
            System.out.println("Employee Deleted Successfully!");
            System.out.println("==================================");

        } else {

            System.out.println("\nEmployee ID Not Found.");

        }

    }
    public void searchEmployee() {

        while (true) {

            System.out.println("\n========== SEARCH EMPLOYEE ==========");

            System.out.println("1. Search By ID");
            System.out.println("2. Search By First Name OR Last Name");
            System.out.println("3. Back");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("\nEnter Employee ID : ");

                    int id = sc.nextInt();
                    sc.nextLine();

                    Employee employee = employeeDatabase.searchEmployeeById(id);

                    if (employee == null) {

                        System.out.println("\nEmployee Not Found.");

                    } else {

                        System.out.println("\nEmployee Details");

                        System.out.println("----------------------------------------------");

                        System.out.println("ID : " + employee.getEmployeeId());

                        System.out.println("Name : " + employee.getFirstName()
                                + " "
                                + employee.getLastName());

                        System.out.println("Email : " + employee.getEmail());

                        System.out.println("Phone : " + employee.getPhone());

                        System.out.println("Salary : " + employee.getSalary());

                        System.out.println("Joining Date : " + employee.getJoiningDate());

                        System.out.println("Department : " + employee.getDepartmentName());

                    }

                    break;

                case 2:

                    System.out.print("\nEnter First Name OR Last Name: ");

                    String name = sc.nextLine();

                    ArrayList<Employee> employeeList =
                            employeeDatabase.searchEmployeeByName(name);

                    if (employeeList.isEmpty()) {

                        System.out.println("\nNo Employees Found.");

                    } else {

                        for (Employee emp : employeeList) {

                            System.out.println("--------------------------------");

                            System.out.println("ID : " + emp.getEmployeeId());

                            System.out.println("Name : "
                                    + emp.getFirstName()
                                    + " "
                                    + emp.getLastName());

                            System.out.println("Department : "
                                    + emp.getDepartmentName());

                        }

                    }

                    break;

                case 3:

                    return;

                default:

                    System.out.println("\nInvalid Choice.");

            }

        }

    }

}