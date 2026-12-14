import db.DB;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        Connection conn = null;
        Statement stm = null;
        ResultSet rs = null;

        try {
            conn = DB.getConnection();
            stm = conn.createStatement();

            rs = stm.executeQuery("SELECT * FROM department");

            while (rs.next()){
                System.out.println(rs.getInt("id") + ", " + rs.getString("name"));
            }

        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            DB.closeResultSet(rs);
            DB.closeConnection();
            DB.closeStatment(stm);
        }

    }
}