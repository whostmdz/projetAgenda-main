package agenda;

import java.sql.Date;
import org.junit.Test;
import static org.junit.Assert.*;

public class TaskTest {
    @Test
    public void testTask() {
        Task task = new Task();
        task.setId(1);
        task.setNom("Reviser Java");
        task.setDescription("Faire le TP");
        task.setDateEcheance(Date.valueOf("2027-01-10"));
        assertEquals(1, task.getId());
        assertEquals("Reviser Java", task.getNom());
        assertEquals("Faire le TP", task.getDescription());
        assertEquals(Date.valueOf("2027-01-10"), task.getDateEcheance());
    }

    @Test
    public void testSingleton() {
        assertSame(TaskDAOMysql.getInstance(), TaskDAOMysql.getInstance());
    }
}
