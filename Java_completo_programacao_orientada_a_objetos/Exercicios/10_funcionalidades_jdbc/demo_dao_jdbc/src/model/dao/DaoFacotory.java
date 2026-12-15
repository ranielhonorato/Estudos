package model.dao;

import model.dao.impl.SellerDaoJDBC;

public class DaoFacotory {
    
    public static SellerDao createSellerDao() {
        return new SellerDaoJDBC();
    }
}
