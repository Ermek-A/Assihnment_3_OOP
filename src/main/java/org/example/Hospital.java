package org.example;
import java.util.ArrayList;
import java.util.List;

public class Hospital {
    private String name;
    private String location;
    private List<Department> departments;

    public Hospital(String name, String location) {
        this.name = name;
        this.location = location;
        this.departments = new ArrayList<>();
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }
}
