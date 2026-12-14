import db.DB;
import db.DbIntegrityException;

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
                    "DELETE FROM department "
                        + "WHERE "
                        + "Id = ?");

            stm.setInt(1,2);

            int linhasAlteradas = stm.executeUpdate();

            System.out.println("Feito! Id = " + linhasAlteradas);
        } catch (SQLException e) {
            throw new DbIntegrityException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
            DB.closeConnection();
        }
    }
}