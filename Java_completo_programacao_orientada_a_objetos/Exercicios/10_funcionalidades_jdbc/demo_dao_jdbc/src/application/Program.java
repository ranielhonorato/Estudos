package application;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

import model.dao.DaoFacotory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SellerDao sellerDao = DaoFacotory.createSellerDao();
        DepartmentDao departmentDao = DaoFacotory.createDepartmentDao();

        System.out.println("=== MENU TESTES ===");
        System.out.println(" 1 - Testes SELLER ");
        System.out.println(" 2 - Testes DEPARTMENT");
        String opcao = sc.nextLine();

        if (opcao.equals("1")) {
            System.out.println("=== Teste 01: Seller findById ===");
            Seller seller = sellerDao.findById(3);
            System.out.println(seller);

            System.out.println("\n=== Teste 02: Seller findByDepartment ===");
            Department dp = new Department(1, null);
            List<Seller> list = sellerDao.findByDepartment(dp);

            for (Seller obj : list) {
                System.out.println(obj);
            }

            System.out.println("\n=== Teste 03:  findAll ===");
            list = sellerDao.findAll();

            for (Seller obj : list) {
                System.out.println(obj);
            }

            System.out.println("\n=== Teste 04: Insert seller ===");
            Seller newSeller = new Seller(null, "Pedro", "pedro@pedro.com", new Date(), 3000.00, dp);
            sellerDao.insert(newSeller);
            System.out.println("Inserido! Novo id = " + newSeller.getId());

            System.out.println("\n=== Teste 05: Update seller ===");
            seller = sellerDao.findById(2);
            seller.setName("Maria Vieira");
            sellerDao.update(seller);
            System.out.println("Update finalizado!");

            System.out.println("\n=== Teste 06: Delete seller ===");
            System.out.println("Digite um id para o teste de delet: ");
            int id = sc.nextInt();
            sellerDao.deleteById(id);
            System.out.println("id " + id + " deletado com sucesso");
        } else {
            System.out.println("\n=== Teste 01: Inserir departamento ===");
            Department dp = new Department(null, "ferramentas");
            departmentDao.insert(dp);
            System.out.println("Novo departmento inserido com sucesso");

            System.out.println("\n=== Teste 02: Deletar por id department ===");
            departmentDao.deleteById(17);
            System.out.println("Id deletado com sucesso!");

            System.out.println("\n=== Teste 03: Atualizar por id department ===");
            dp = departmentDao.findById(15);
            dp.setName("showroom");
            departmentDao.update(dp);
            System.out.println("Atualização por id finalizada!");

            System.out.println("\n=== Teste 04: Buscar todos departamentos ===");
            List<Department> dpList = departmentDao.findAll();
            for (Department dep : dpList) {
                System.out.println(dep);
            }
        }
    }
}