package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private String deptName;
    private List<Section> sections;

    public Department(String name) {
        this.deptName = name;
        this.sections = new ArrayList<>();
    }

    public String getName() { return deptName; }
    public List<Section> getSections() { return sections; }

    public void addSection(Section section) {
        this.sections.add(section);
    }
}