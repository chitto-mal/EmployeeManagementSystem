package menu;

import java.util.ArrayList;
import database.UserDatabase;
import database.DepartmentDatabase;
import model.Department;
import java.util.Scanner;

public class MainMenu {

    Scanner sc = new Scanner(System.in);

    DepartmentDatabase departmentDatabase = new DepartmentDatabase();

    UserDatabase userDatabase = new UserDatabase();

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

                    System.out.println("\nEmployee Module Coming Soon.");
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

}