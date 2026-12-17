package org.example;

public class Main {
    static void main(String[] args) {
        Department department = new Department("computer science");
        Course course = new Course("programming 1", 3, department);
        course.addAssignment("Assignment01", 10);
        course.addAssignment("Assignment02", 15);
        course.addAssignment("Assignment03", 15);
        course.addAssignment("Exam01", 25);
        course.addAssignment("Exam02", 35);

        Address address = new Address(10, "King St", "Toronto", Province.ON, "M5V1A1");
        Student ethan = new Student("ethan collins", Gender.MALE, address, department);
        Student lucas = new Student("lucas bennett", Gender.MALE, address, department);
        Student ava = new Student("ava harrington", Gender.FEMALE, address, department);
        ethan.registerCourse(course);
        lucas.registerCourse(course);
        ava.registerCourse(course);

        if (course.isAssignmentWeightValid()) {
            course.generateScores();
            course.displayScores();
        }
    }
}
