package agenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TaskDAOMysql implements TaskDAO {
    private static TaskDAOMysql instanceDao;

    private TaskDAOMysql() {
    }

    public static TaskDAOMysql getInstance() {
        if (instanceDao == null) {
            instanceDao = new TaskDAOMysql();
        }
        return instanceDao;
    }

    @Override
    public void ajouterTache(Task task) {
        String sql = "INSERT INTO taches (nom, description, date_echeance) VALUES (?, ?, ?)";
        try (Connection connexion = ConnexionBDD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, task.getNom());
            ps.setString(2, task.getDescription());
            ps.setDate(3, task.getDateEcheance());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    task.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void mettreAJourTache(Task task) {
        String sql = "UPDATE taches SET nom = ?, description = ?, date_echeance = ? WHERE id = ?";
        try (Connection connexion = ConnexionBDD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setString(1, task.getNom());
            ps.setString(2, task.getDescription());
            ps.setDate(3, task.getDateEcheance());
            ps.setInt(4, task.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void supprimerTache(int taskId) {
        String sql = "DELETE FROM taches WHERE id = ?";
        try (Connection connexion = ConnexionBDD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Task obtenirTache(int taskId) {
        String sql = "SELECT * FROM taches WHERE id = ?";
        try (Connection connexion = ConnexionBDD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Task(rs.getInt("id"), rs.getString("nom"),
                            rs.getString("description"), rs.getDate("date_echeance"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public List<Task> obtenirToutesLesTaches() {
        List<Task> taches = new ArrayList<Task>();
        String sql = "SELECT * FROM taches";
        try (Connection connexion = ConnexionBDD.getConnection();
             PreparedStatement ps = connexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Task task = new Task(rs.getInt("id"), rs.getString("nom"),
                        rs.getString("description"), rs.getDate("date_echeance"));
                taches.add(task);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return taches;
    }
}
