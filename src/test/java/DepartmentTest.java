import org.junit.jupiter.api.Test;
import org.example.Department;
import static org.junit.jupiter.api.Assertions.*;

public class DepartmentTest {
    @Test
    void invalidNameDoesNotUseAnId() {
        int next = Department.getNextId();
        assertEquals(false, Department.isDepartmentNameValid(null));
        assertEquals(false, Department.isDepartmentNameValid("   "));
        Department bad = new Department("Math 1");
        assertEquals(null, bad.getDepartmentName());
        assertEquals(null, bad.getDepartmentId());
        assertEquals(next, Department.getNextId());
    }

    @Test
    void formatsIdAndName() {
        int next = Department.getNextId();
        Department department = new Department("computer SCIENCE");
        assertEquals(String.format("D%02d", next), department.getDepartmentId());
        assertEquals(next + 1, Department.getNextId());
        assertEquals("Computer Science", department.getDepartmentName());
        department.setDepartmentName("fine arts");
        department.setDepartmentName("arts!");
        assertEquals("Fine Arts", department.getDepartmentName());
    }
}
