//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/database_docker";
        String user = "default";
        String pass = "123";

        DatabaseDocker db = new DatabaseDocker(url, user, pass);
        db.connect();
    }
}