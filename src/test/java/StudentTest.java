import org.example.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentTest {
    private Department department = new Department("math");
    private Course course = new Course("algebra", 3, department);
    private Student student = new Student("ava LEE", Gender.FEMALE, null, department);

    @Test
    void formatsStudentAndListsCoursesWithoutRecursion() {
        assertEquals("Ava Lee", student.getStudentName());
        student.setStudentName("ava SMITH");
        assertEquals(student.getStudentId() + ", Ava Smith, Math", student.toSimplifiedString());
        assertEquals(String.format("S%06d", Student.getNextId() - 1), student.getStudentId());
        student.registerCourse(course);
        assertEquals(true, student.toString().contains(course.getCourseId() + ", Algebra, Math"));
        assertEquals(true, course.toString().contains(student.toSimplifiedString()));
    }

    @Test
    void droppingFirstStudentPreservesSecondStudentsScores() {
        course.addAssignment("Exam", 100);
        assertEquals(false, student.dropCourse(course));
        assertEquals(true, student.registerCourse(course));
        assertEquals(false, student.registerCourse(course));
        Student second = new Student("Ben", Gender.MALE, null, department);
        second.registerCourse(course);
        Assignment exam = course.getAssignments().get(0);
        exam.getScores().set(1, 87);
        course.getFinalScores().set(1, 87);
        assertEquals(true, student.dropCourse(course));
        assertEquals(false, student.dropCourse(course));
        assertEquals(true, student.getRegisteredCourses().isEmpty());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(second, course.getRegisteredStudents().get(0));
        assertEquals(87, exam.getScores().get(0));
        assertEquals(87, course.getFinalScores().get(0));
    }

    @Test
    void testStudentEquals() {
        Student second = new Student("Ava Lee", Gender.FEMALE, null, department);

        assertEquals(true, student.equals(student));
        assertEquals(false, student.equals(second));
        assertEquals(false, student.equals(null));
    }
}
