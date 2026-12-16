import org.example.Assignment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AssignmentTest {
    @Test
    void averageSkipsMissingScores() {
        Assignment quiz = new Assignment("Quiz", 25);
        assertEquals(0, quiz.calcAssignmentAvg());
        quiz.getScores().add(80);
        quiz.getScores().add(null);
        quiz.getScores().add(91);
        assertEquals(85.5, quiz.calcAssignmentAvg());
        assertEquals(false, quiz.toString().contains("scores"));
        Assignment second = new Assignment("Quiz", 25);
        assertEquals(false, quiz.getAssignmentId().equals(second.getAssignmentId()));
    }

    @Test
    void generatesOneValidScorePerStudent() {
        Assignment exam = new Assignment("Exam", 100);
        for (int i = 0; i < 100; i++) {
            exam.getScores().add(null);
        }
        exam.generateRandomScore();
        assertEquals(100, exam.getScores().size());
        for (int score : exam.getScores()) {
            assertEquals(true, score >= 0 && score <= 100);
        }
    }
}
