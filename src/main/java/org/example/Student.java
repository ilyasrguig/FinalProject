package org.example;

import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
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

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Enrolls the student once and returns true if added.
     */
    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }
        return course.registerStudent(this);
    }

    /**
     * Removes the student and their scores if enrolled.
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);

        int index = course.getRegisteredStudents().indexOf(this);
        course.getRegisteredStudents().remove(index);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(index);
        }
        course.getFinalScores().remove(index);
        return true;
    }

    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", " + department.getDepartmentName();
    }

    public String toString() {
        String result = studentId + ", " + studentName + ", " + gender + ", " + address
                + ", " + department + "\nRegistered courses:";
        for (Course course : registeredCourses) {
            result += "\n" + course.getCourseId() + ", " + course.getCourseName()
                    + ", " + course.getDepartment().getDepartmentName();
        }
        return result;
    }

    public boolean equals(Student other) {
        return other != null && studentId.equals(other.studentId);
    }
}
