import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import db.DB;
import db.DbException;

public class Main {
    public static void main(String[] args) {

        Connection conn = null;
        Statement stm = null;
        ResultSet rs = null;

        try {
            conn = DB.getConnection();

            stm = conn.createStatement();

            conn.setAutoCommit(false);

            int afetadas1 = stm.executeUpdate("UPDATE seller SET basesalary = 2090 WHERE departmentid = 1");
            
            /*
            int x = 1;
            if (x < 2){
                throw new SQLException("Fake error");
            }
            */

            int afetadas2 = stm.executeUpdate("UPDATE seller SET basesalary = 3090 WHERE departmentid = 2");

            conn.commit();

            System.out.println("Linhas afetadas: " + afetadas1);
            System.out.println("Linhas afetadas: " + afetadas2);

        } catch (SQLException e) {
            e.printStackTrace();
            try {
                conn.rollback();
                throw new DbException("Transação não concluida, rollback efetuado! \nErro: " + e.getMessage());
            } catch (SQLException e1) {
                throw new DbException("Erro ao tentar efetuar rollback! Erro: " + e.getMessage());
            }
        } finally {
            DB.closeResultSet(rs);
            DB.closeConnection();
            DB.closeStatment(stm);
        }

    }
}