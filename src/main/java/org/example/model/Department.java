package org.example.model;
import java.util.ArrayList;
import java.util.List;

public class Department {
    private String deptName;
    private List<Section> sections = new ArrayList<>();

    public Department(String name) { this.deptName = name; }
    public List<Section> getSections() { return sections; }
    public String getName() { return deptName; }
}