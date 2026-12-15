package application;

import java.util.Date;

import model.dao.DaoFacotory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {
    public static void main(String[] args) {

        SellerDao sellerDao = DaoFacotory.createSellerDao();

        Seller seller = sellerDao.findById(3);
        
        System.out.println(seller);
    }
}