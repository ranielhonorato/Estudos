package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.DB;
import db.DbException;
import model.dao.DepartmentDao;
import model.entities.Department;

public class DepartmentDaoJDBC implements DepartmentDao {

    private Connection conn;

    public DepartmentDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Department obj) {
        PreparedStatement stm = null;

        try {
            stm = conn.prepareStatement("INSERT INTO department (name) "
                    + "VALUES (?)", stm.RETURN_GENERATED_KEYS);

            stm.setString(1, obj.getName());

            int linhasAfetadas = stm.executeUpdate();

            if (linhasAfetadas > 0) {
                ResultSet rs = stm.getGeneratedKeys();
                if (rs.next()) {
                    int id = rs.getInt(1);
                    obj.setId(id);
                    DB.closeResultSet(rs);
                }
            }

        } catch (Exception e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
        }
    }

    @Override
    public void update(Department obj) {
        PreparedStatement stm = null;
        try {
            stm = conn.prepareStatement(
                    "UPDATE department "
                            + "SET name = ? "
                            + "WHERE id = ?");

            stm.setString(1, obj.getName());
            stm.setInt(2, obj.getId());

            int linhasAfetadas = stm.executeUpdate();
            if (linhasAfetadas == 0) {
                throw new DbException("Erro inesperado, nenhuma alteração realizada! ");
            }

        } catch (Exception e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
        }
    }

    @Override
    public void deleteById(Integer id) {
        PreparedStatement stm = null;
        try {
            stm = conn.prepareStatement(
                    "DELETE FROM department "
                            + "WHERE id = ?");

            stm.setInt(1, id);
            
            int linhasAfetadas = stm.executeUpdate();
            
            if(linhasAfetadas == 0){
                throw new DbException("O id não existe");
            }
            

        } catch (Exception e) {
            throw new DbException(e.getMessage());
        }

    }

    @Override
    public Department findById(Integer id) {
        PreparedStatement stm = null;
        ResultSet rs = null;
        try {
            stm = conn.prepareStatement(
                    "SELECT * FROM department "
                            + "WHERE id = ?");

            stm.setInt(1, id);

            rs = stm.executeQuery();
            if (rs.next()) {
                Department dp = instantieteDepartment(rs);
                return dp;
            }
            return null;
        } catch (Exception e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatment(stm);
        }
    }

    @Override
    public List<Department> findAll() {
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Department> list = new ArrayList<>();

        try {
            stm = conn.prepareStatement(
                    "SELECT * FROM department",
                    stm.RETURN_GENERATED_KEYS);

            rs = stm.executeQuery();

            while (rs.next()) {
                Department dp = instantieteDepartment(rs);
                list.add(dp);
            }
            return list;
        } catch (Exception e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatment(stm);
        }
    }

    private Department instantieteDepartment(ResultSet rs) throws SQLException {
        Department dp = new Department();
        dp.setId(rs.getInt("id"));
        dp.setName(rs.getString("name"));

        return dp;
    }

}
