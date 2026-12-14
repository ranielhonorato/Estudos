import db.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        Connection conn = null;
        PreparedStatement stm = null;

        try {
            conn = DB.getConnection();
            stm = conn.prepareStatement(
                        "UPDATE seller "
                            + "SET basesalary = basesalary + ? "
                            + "WHERE "
                            + "(departmentid = ?)"
            );

            stm.setDouble(1, 350);
            stm.setInt(2, 3);

            int linhasAfetadas = stm.executeUpdate();

            System.out.println("Feito! Linhas afetadas: " + linhasAfetadas);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            DB.closeStatment(stm);
            DB.closeConnection();
        }
    }
}