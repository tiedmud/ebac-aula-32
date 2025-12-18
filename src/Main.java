import java.sql.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!\n\n");

        String url = "jdbc:mysql://localhost:3306/ebac?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "Fresh$183091";

        /*try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco de dados!");

            String sql = "INSERT INTO usuarios (nome, email) values (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, "Fernando");
            stmt.setString(2, "fernando@f.com");

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Registro efetuado com sucesso!");
            } else {
                System.out .println("Registro efetuado com erro!");
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco de dados!");

            String sql = "DELETE FROM usuarios where nome = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, "Ricardo");

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Registro efetuado com sucesso!");
            } else {
                System.out .println("Registro efetuado com erro!");
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco de dados!");

            String sql = "UPDATE usuarios SET email = ? WHERE nome = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, "luiza2@a.com");
            stmt.setString(2, "Luiza");

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Registro efetuado com sucesso!");
            } else {
                System.out .println("Registro efetuado com erro!");
            }

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }*/

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco de dados!\n");

            String sql = "SELECT * from usuarios";

            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Integer empId = rs.getInt(1);
                String nome = rs.getString(2);
                String email = rs.getString(3);

                System.out.println("Id:" + empId);
                System.out.println("Nome:" + nome);
                System.out.println("E-mail:" + email);
                System.out.println("\n");
            }

            rs.close();

            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
    }
}