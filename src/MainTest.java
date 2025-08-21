import org.junit.jupiter.api.Assertions;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testAreAnagrams() {
        Assertions.assertTrue(Main.areAnagrams("сухари", "хариус"));
        Assertions.assertFalse(Main.areAnagrams("вобла", "вилка"));
    }

    @Test
    public void testHasDuplicates() {
        Assertions.assertTrue(Main.hasDuplicates(List.of(1, 2, 3, 4, 3)));
        Assertions.assertFalse(Main.hasDuplicates(List.of(1, 2, 3, 4, 5)));
    }

    @Test
    public void testGetStudentMaxBall() {
        Map<String, Integer> students = new HashMap<>();
        students.put("Иванов", 20);
        students.put("Смирнов", 19);
        students.put("Кузнецов", 23);
        students.put("Попов", 30);
        students.put("Васильев", 27);
        students.put("Петров", 28);
        assertEquals("Попов", Main.getStudentMaxBall(students).toString());
    }
}