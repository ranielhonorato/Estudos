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
import model.dao.DaoFacotory;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insert'");
    }

    @Override
    public void update(Seller obj) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void deleteById(Integer id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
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