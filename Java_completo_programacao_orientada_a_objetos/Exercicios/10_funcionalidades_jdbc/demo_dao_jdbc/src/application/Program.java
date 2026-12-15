package application;

import java.util.Date;

import model.dao.DaoFacotory;
import model.dao.SellerDao;
import model.dao.impl.SellerDaoJDBC;
import model.entities.Department;
import model.entities.Seller;

public class Program {
    public static void main(String[] args) {

        Department obj = new Department(1, "books");
        
        Seller seller = new Seller(21,"Bob","bob@gmail.com", new Date(), 3000.0, obj);

        SellerDao sellerDao = DaoFacotory.createSellerDao();

        System.out.println(seller);
    }
}