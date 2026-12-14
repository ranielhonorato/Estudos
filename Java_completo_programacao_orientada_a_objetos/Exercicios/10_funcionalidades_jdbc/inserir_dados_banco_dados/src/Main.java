import db.DB;

import java.sql.*;
import java.text.SimpleDateFormat;

public class Main {
    public static void main(String[] args) {

        Connection conn = null;
        PreparedStatement stm = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try {
            conn = DB.getConnection();
            stm = conn.prepareStatement(
                    "INSERT INTO seller "
                            + "(name, email, birthdate, basesalary, departmentid) "
                            + "VALUES (?,?,?,?,?)",
                            Statement.RETURN_GENERATED_KEYS);

            stm.setString(1, "Maria");
            stm.setString(2, "maira@gmail.com");
            stm.setDate(3, new java.sql.Date(02 / 02 / 2002));
            stm.setInt(4, 2400);
            stm.setInt(5, 2);

            int linhasAlteradas = stm.executeUpdate();

            if (linhasAlteradas > 0) {
                ResultSet rs = stm.getGeneratedKeys();
                while (rs.next()) {
                    int id = rs.getInt(1);
                    System.out.println("Feito! Id = " + id);
                }
            } else {
                System.out.println("Nenhuma alteração realizada!");
            }
            ;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DB.closeStatment(stm);
            DB.closeConnection();
        }
    }
}