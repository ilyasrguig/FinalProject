import org.junit.jupiter.api.Test;
import util.Util;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UtilTest {
    @Test
    void capitalizesEachWord() {
        assertEquals("Computer Science And Math", Util.toTitleCase("computer SCIENCE and math"));
        assertEquals("A B", Util.toTitleCase(" a  b "));
        assertEquals("", Util.toTitleCase(""));
        assertEquals(null, Util.toTitleCase(null));
    }
}
