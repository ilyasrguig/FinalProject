package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
@EqualsAndHashCode
public class Student {
    @Getter
    private static int nextId = 1;
    private final String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses = new ArrayList<>();

    public Student(String studentName, Gender gender, Address address, Department department) {
        studentId = String.format("S%06d", nextId);
        nextId++;
        setStudentName(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
    }


}
