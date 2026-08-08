package model;

public class Employee {

    private int employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private double salary;
    private String joiningDate;
    private int departmentId;
    private String departmentName;

    // Default Constructor
    public Employee(String departmentName) {

        this.departmentName = departmentName;
    }

    // Parameterized Constructor
    public Employee(int employeeId,
                    String firstName,
                    String lastName,
                    String email,
                    String phone,
                    double salary,
                    String joiningDate,
                    int departmentId, String departmentName) {

        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Employee() {

    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public double getSalary() {
        return salary;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    // Setters

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    @Override
    public String toString() {

        return employeeId + " | "
                + firstName + " "
                + lastName + " | "
                + email + " | "
                + phone + " | "
                + salary + " | "
                + joiningDate + " | "
                + departmentId;

    }

}