package agenda;

import java.sql.Connection;
import java.sql.SQLException;
import org.junit.Test;
import static org.junit.Assert.*;

public class ConnexionBDDTest {
    @Test
    public void testConnexion() throws SQLException {
        try (Connection connexion = ConnexionBDD.getConnection()) {
            assertNotNull(connexion);
            assertFalse(connexion.isClosed());
        }
    }
}
