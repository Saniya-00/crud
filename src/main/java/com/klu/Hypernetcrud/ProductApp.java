package com.klu.Hypernetcrud;

import java.util.List;

import com.klu.dao.ProductDao;
import com.klu.entity.Product;

public class ProductApp {

    public static void main(String[] args) {

        ProductDao pdao = new ProductDao();

        // ---------- INSERT ----------
        Product p1 = new Product();
        p1.setProductId(101);
        p1.setProductName("Laptop");
        p1.setProductQuantity(5);
        p1.setProductPrice(55000);
        pdao.saveProduct(p1);

        Product p2 = new Product();
        p2.setProductId(102);
        p2.setProductName("Mouse");
        p2.setProductQuantity(20);
        p2.setProductPrice(500);
        pdao.saveProduct(p2);

        // ---------- SELECT ALL ----------
        System.out.println("All Products:");
        List<Product> list = pdao.getAllProducts();
        for (Product p : list) {
            System.out.println(p);
        }

        // ---------- SELECT BY ID ----------
        Product pr = pdao.getById(101);
        System.out.println("Product with ID 101: " + pr);

        // ---------- UPDATE ----------
        Product upd = new Product();
        upd.setProductId(101);
        upd.setProductName("Gaming Laptop");
        upd.setProductQuantity(3);
        upd.setProductPrice(75000);
        pdao.updateProduct(upd);

        // ---------- DELETE ----------
        pdao.deleteProduct(102);

        // ---------- FINAL SELECT ----------
        System.out.println("After Update & Delete:");
        for (Product p : pdao.getAllProducts()) {
            System.out.println(p);
        }
    }
}