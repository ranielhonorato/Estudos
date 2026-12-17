package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import db.DB;
import db.DbException;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class SellerDaoJDBC implements SellerDao {

    private Connection conn;

    public SellerDaoJDBC(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Seller obj) {
        PreparedStatement stm = null;

        try {
            stm = conn.prepareStatement(
                    "INSERT INTO seller "
                            + "(name, email, birthdate, basesalary, departmentid) "
                            + "VALUES (?, ?, ?, ?, ?)",
                    stm.RETURN_GENERATED_KEYS);

            stm.setString(1, obj.getName());
            stm.setString(2, obj.getEmail());
            stm.setDate(3, new java.sql.Date(obj.getBirthDate().getTime()));
            stm.setDouble(4, obj.getBaseSalary());
            stm.setInt(5, obj.getDepartment().getId());

            int linhasAfetadas = stm.executeUpdate();

            if (linhasAfetadas > 0) {
                ResultSet rs = stm.getGeneratedKeys();
                if (rs.next()) {
                    int id = rs.getInt(1);
                    obj.setId(id);
                    DB.closeResultSet(rs);
                }
            } else {
                throw new DbException("Erro inesperado! Nenhuma linha foi alterada");
            }

        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
        }
    }

    @Override
    public void update(Seller obj) {
        PreparedStatement stm = null;
        try {
            stm = conn.prepareStatement(
                    "UPDATE seller "
                            + "SET name = ?, email = ?, birthdate = ?, basesalary = ?, departmentid = ? "
                            + "WHERE id = ?");

            stm.setString(1, obj.getName());
            stm.setString(2, obj.getEmail());
            stm.setDate(3, new java.sql.Date(obj.getBirthDate().getTime()));
            stm.setDouble(4, obj.getBaseSalary());
            stm.setInt(5, obj.getDepartment().getId());
            stm.setInt(6, obj.getId());

            stm.executeUpdate();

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
                    "DELETE FROM seller "
                            + "WHERE id = ?");

            stm.setInt(1, id);

            int linhaAfetada = stm.executeUpdate();
            
            if (linhaAfetada == 0){
                throw new DbException("O id não existe! ");
            }

        } catch (Exception e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
        }
    }

    @Override
    public Seller findById(Integer id) {
        PreparedStatement stm = null;
        ResultSet rs = null;

        try {
            stm = conn.prepareStatement(
                    "SELECT seller.*, department.name as DepName "
                            + "FROM seller INNER JOIN department "
                            + "ON seller.departmentid = department.id "
                            + "WHERE seller.id = ?");

            stm.setInt(1, id);
            rs = stm.executeQuery();

            if (rs.next()) {
                Department dp = instantiateDepartment(rs);
                Seller obj = instantiateSeller(rs, dp);
                return obj;
            }
            return null;
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatment(stm);
            DB.closeResultSet(rs);
        }

    }

    @Override
    public List<Seller> findByDepartment(Department department) {
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Seller> list = new ArrayList<>();

        try {
            stm = conn.prepareStatement(
                    "SELECT seller.*,department.Name as DepName "
                            + "FROM seller INNER JOIN department "
                            + "ON seller.departmentid = department.id "
                            + "WHERE departmentid = ? ORDER BY name");

            stm.setInt(1, department.getId());
            rs = stm.executeQuery();

            Map<Integer, Department> map = new HashMap<>();

            while (rs.next()) {

                Department dp = map.get(rs.getInt("departmentid"));

                if (dp == null) {
                    dp = instantiateDepartment(rs);
                    map.put(rs.getInt("departmentid"), dp);
                }

                Seller obj = instantiateSeller(rs, dp);
                list.add(obj);
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatment(stm);
        }

        return list;
    }

    @Override
    public List<Seller> findAll() {
        PreparedStatement stm = null;
        ResultSet rs = null;
        List<Seller> list = new ArrayList<>();

        try {
            stm = conn.prepareStatement(
                    "SELECT seller.*,department.Name as DepName "
                            + "FROM seller INNER JOIN department "
                            + "ON seller.departmentid = department.id "
                            + "ORDER BY name");

            rs = stm.executeQuery();

            Map<Integer, Department> map = new HashMap<>();

            while (rs.next()) {

                Department dp = map.get(rs.getInt("departmentid"));

                if (dp == null) {
                    dp = instantiateDepartment(rs);
                    map.put(rs.getInt("departmentid"), dp);
                }

                Seller obj = instantiateSeller(rs, dp);
                list.add(obj);
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeResultSet(rs);
            DB.closeStatment(stm);
        }

        return list;
    }

    private Department instantiateDepartment(ResultSet rs) throws SQLException {
        Department dp = new Department();
        dp.setId(rs.getInt("departmentid"));
        dp.setName(rs.getString("DepName"));

        return dp;
    }

    private Seller instantiateSeller(ResultSet rs, Department dp) throws SQLException {
        Seller obj = new Seller();
        obj.setId(rs.getInt("id"));
        obj.setName(rs.getString("name"));
        obj.setEmail(rs.getString("email"));
        obj.setBaseSalary(rs.getDouble("basesalary"));
        obj.setBirthDate(rs.getDate("birthdate"));
        obj.setDepartment(dp);
        return obj;
    }
}