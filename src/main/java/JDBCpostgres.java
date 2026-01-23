import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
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

            String nome = "teste";
            Integer idade = 199;
            String adionaDados = "INSERT INTO public.tab_cadastro (nome, idade) VALUES(?, ?);";
            PreparedStatement pst = conn.prepareStatement(adionaDados);
            pst.setString(1, nome);
            pst.setInt(2, idade);

            pst.execute();
            System.out.println("usuário: " + nome + " | idade: " + idade + " | cadastro realizado!");

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
