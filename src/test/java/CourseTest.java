import org.example.Course;
import org.example.Department;
import org.example.Gender;
import org.example.Student;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourseTest {
    private Department department = new Department("math");
    private Course course = new Course("algebra", 3, department);
    private Student student = new Student("ava LEE", Gender.FEMALE, null, department);

    @Test
    void formatsCourseAndChecksWeightTotal() {
        String id = "C-" + department.getDepartmentId() + String.format("-%02d", Course.getNextId() - 1);
        assertEquals(id + ", Algebra, 3.0, Math", course.toSimplifiedString());
        course.setCourseName("linear ALGEBRA");
        assertEquals("Linear Algebra", course.getCourseName());
        assertEquals(true, course.addAssignment("Quiz", 25));
        assertEquals(false, course.isAssignmentWeightValid());
        course.addAssignment("Exam", 75);
        assertEquals(true, course.isAssignmentWeightValid());
        assertEquals(true, course.toString().contains("Valid assignment weights: true"));
    }

    @Test
    void registersOnceAndAddsMissingScores() {
        course.addAssignment("Quiz", 25);
        assertEquals(true, course.registerStudent(student));
        assertEquals(false, course.registerStudent(student));
        assertEquals(course, student.getRegisteredCourses().get(0));
        assertEquals(1, course.getFinalScores().size());
        assertEquals(null, course.getFinalScores().get(0));
        assertEquals(null, course.getAssignments().get(0).getScores().get(0));
        course.addAssignment("Exam", 75);
        assertEquals(null, course.getAssignments().get(1).getScores().get(0));
    }

    @Test
    void roundsAfterWeighting() {
        course.registerStudent(student);
        course.addAssignment("Quiz", 25);
        course.addAssignment("Exam", 75);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);
        int[] averages = course.calcStudentsAverage();
        assertEquals(1, averages.length);
        assertEquals(88, averages[0]);
    }

    @Test
    void generatesAndDisplaysFinalScore() {
        course.registerStudent(student);
        course.addAssignment("Exam", 100);
        course.generateScores();
        Integer score = course.getAssignments().get(0).getScores().get(0);
        assertEquals(true, score != null);
        assertEquals(score, course.getFinalScores().get(0));
        String table = course.getScoreTable();
        assertEquals(true, table.contains("Final Score"));
        assertEquals(true, table.contains("Ava Lee"));
        assertEquals(true, table.contains("Exam"));
        assertEquals(true, table.contains("Average"));
        assertEquals(true, table.contains(" " + score + "\n"));
    }

    @Test
    void testCourseEquals() {
        Course second = new Course("Algebra", 3, department);

        assertEquals(true, course.equals(course));
        assertEquals(false, course.equals(second));
        assertEquals(false, course.equals(null));
    }
}
