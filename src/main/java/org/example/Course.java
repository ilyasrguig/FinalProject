package org.example;

import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Course {
    @Getter
    private static int nextId = 1;
    private final String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments = new ArrayList<>();
    private List<Student> registeredStudents = new ArrayList<>();
    private List<Integer> finalScores = new ArrayList<>();

    public Course(String courseName, double credits, Department department) {
        courseId = "C-" + department.getDepartmentId() + String.format("-%02d", nextId);
        nextId++;
        setCourseName(courseName);
        this.credits = credits;
        this.department = department;
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    public boolean isAssignmentWeightValid() {
        double total = 0;
        for (Assignment assignment : assignments) {
            total += assignment.getWeight();
        }
        return Math.abs(total - 100) < 0.000001;
    }

    /**
     * registers the student
     * @param student the student to be registered
     * @return the student registered
     */
    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        student.getRegisteredCourses().add(this);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
            finalScores.set(i, null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * Returns rounded weighted grades in enrollment order.
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < averages.length; i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight();
                }
            }
            averages[i] = (int) Math.round(total / 100);
        }
        return averages;
    }

    /**
     * Generate scores
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Prints student grades and assignment averages.
     */
    public void displayScores() {
        System.out.print(getScoreTable());
    }

    /**
     * create a score table
     * @return score table
     */
    public String getScoreTable() {
        String table = "Course: " + courseName + "(" + courseId + ")\n";

        table += String.format("%21s", "");

        for (Assignment assignment : assignments) {
            table += String.format("%15s", assignment.getAssignmentName());
        }
        table += String.format("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            table += String.format("%8s%-14s", "", registeredStudents.get(i).getStudentName());

            String scoreFormat ="%14s";

            for (Assignment assignment : assignments) {
                table += String.format(scoreFormat, assignment.getScores().get(i));
                scoreFormat = "%15s";
            }
            table += String.format(scoreFormat, finalScores.get(i)) + "\n";
        }

        table += String.format("%8s%-13s", "", "Average");

        for (Assignment assignment : assignments) {
            table += String.format("%15.0f", assignment.calcAssignmentAvg());
        }
        return table + "\n";
    }

    public String toSimplifiedString() {
        return courseId + ", " + courseName + ", " + credits + ", " + department.getDepartmentName();
    }

    public String toString() {
        String result = toSimplifiedString() + "\nAssignments: " + assignments + "\nRegistered students:";
        for (Student student : registeredStudents) {
            result += "\n" + student.toSimplifiedString();
        }
        return result + "\nValid assignment weights: " + isAssignmentWeightValid();
    }

    public boolean equals(Course other) {
        return other != null && courseId.equals(other.courseId);
    }
}
