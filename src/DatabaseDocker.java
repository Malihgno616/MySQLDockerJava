import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseDocker {
    private String url;
    private String user;
    private String pass;

    public DatabaseDocker(String url, String user, String pass) {
        this.url = url;
        this.user = user;
        this.pass = pass;
    }

    public void setParams(String url, String user, String pass) {
        this.url = url;
        this.user = user;
        this.pass = pass;
    }

    public void connect() {
        try {
            // Opcional: carregar driver explicitamente
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Conexão bem-sucedida!");
            conn.close();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }

}
