package com.klu.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.Product;
import com.klu.util.ProductUtil;

public class ProductDao {

    // INSERT
    public void saveProduct(Product p) {
        Transaction tx = null;
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // SELECT ALL
    public List<Product> getAllProducts() {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.createQuery("from Product", Product.class).list();
        }
    }

    // SELECT BY ID
    public Product getById(int id) {
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            return s.get(Product.class, id);
        }
    }

    // UPDATE
    public void updateProduct(Product p) {
        Transaction tx = null;
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();
            s.merge(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteProduct(int id) {
        Transaction tx = null;
        try (Session s = ProductUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();

            Product p = s.get(Product.class, id);
            if (p != null) {
                s.delete(p);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }
}