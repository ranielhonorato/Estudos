package application;


import model.dao.DaoFacotory;
import model.dao.SellerDao;
import model.entities.Seller;

public class Program {
    public static void main(String[] args) {

        SellerDao sellerDao = DaoFacotory.createSellerDao();
        
        System.out.println("=== Teste 01: Seller findById ===");
        Seller seller = sellerDao.findById(3);
        
        System.out.println(seller);
    }
}