package agenda;

import java.sql.Date;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TaskDAOTest {
    private TaskDAO taskDAO;
    private Task task;

    @Before
    public void initialiser() {
        taskDAO = TaskDAOMysql.getInstance();
        task = new Task("Tache de test", "Description de test", Date.valueOf("2027-01-10"));
        taskDAO.ajouterTache(task);
    }

    @After
    public void nettoyer() {
        if (task != null && task.getId() > 0) {
            taskDAO.supprimerTache(task.getId());
        }
    }

    @Test
    public void testAjoutTache() {
        assertTrue(task.getId() > 0);
        Task tacheAjoutee = taskDAO.obtenirTache(task.getId());
        assertNotNull(tacheAjoutee);
        assertEquals(task.getId(), tacheAjoutee.getId());
        assertEquals(task.getNom(), tacheAjoutee.getNom());
        assertEquals(task.getDescription(), tacheAjoutee.getDescription());
        assertEquals(task.getDateEcheance(), tacheAjoutee.getDateEcheance());
    }

    @Test
    public void testMettreAJourTache() {
        task.setNom("Tache modifiee");
        task.setDescription("Nouvelle description");
        task.setDateEcheance(Date.valueOf("2027-01-15"));
        taskDAO.mettreAJourTache(task);
        Task tacheModifiee = taskDAO.obtenirTache(task.getId());
        assertEquals(task.getNom(), tacheModifiee.getNom());
        assertEquals(task.getDescription(), tacheModifiee.getDescription());
        assertEquals(task.getDateEcheance(), tacheModifiee.getDateEcheance());
    }

    @Test
    public void testSupprimerTache() {
        taskDAO.supprimerTache(task.getId());
        assertNull(taskDAO.obtenirTache(task.getId()));
    }

    @Test
    public void testObtenirToutesLesTaches() {
        List<Task> taches = taskDAO.obtenirToutesLesTaches();
        boolean trouve = false;
        for (Task tache : taches) {
            if (tache.getId() == task.getId()) {
                trouve = true;
            }
        }
        assertTrue(trouve);
    }
}
