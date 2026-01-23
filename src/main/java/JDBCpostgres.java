import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class JDBCpostgres {
    public static void main(String[] args) {
        try {
            String url = "jdbc:postgresql://localhost:5432/rocket_db";
            Properties props = new Properties();
            props.setProperty("user", "postgres");
            props.setProperty("password", "123");
            //props.setProperty("ssl", "true");
            Connection conn = DriverManager.getConnection(url, props);
            System.out.println("Conectado com sucesso");
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
