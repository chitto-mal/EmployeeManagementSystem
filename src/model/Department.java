package model;

public class Department {

    private int departmentId;
    private String departmentName;
    private String location;

    // Default Constructor
    public Department() {

    }

    // Parameterized Constructor
    public Department(int departmentId, String departmentName, String location) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.location = location;

    }

    // Getters

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getLocation() {
        return location;
    }

    // Setters

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public String toString() {

        return departmentId + " | "
                + departmentName + " | "
                + location;

    }

}
