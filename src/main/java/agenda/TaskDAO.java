package agenda;

import java.util.List;

public interface TaskDAO {
    public void ajouterTache(Task task);
    public void mettreAJourTache(Task task);
    public void supprimerTache(int taskId);
    public Task obtenirTache(int taskId);
    public List<Task> obtenirToutesLesTaches();
}
