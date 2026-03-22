package com.klu.store.dao;

import com.klu.store.entity.Product;
import com.klu.store.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ProductDAO {

    /* ---------------- BASIC CRUD (UNCHANGED) ---------------- */

    public void save(Product p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Product getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Product.class, id);
        }
    }

    public void update(Product p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void delete(Product p) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.delete(p);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public List<Product> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Product", Product.class).list();
        }
    }

    /* ---------------- SKILL-3 : SORTING ---------------- */

    public List<Product> sortByPriceAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p ORDER BY p.price ASC", Product.class
            ).list();
        }
    }

    public List<Product> sortByPriceDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p ORDER BY p.price DESC", Product.class
            ).list();
        }
    }

    public List<Product> sortByQtyDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p ORDER BY p.qty DESC", Product.class
            ).list();
        }
    }

    /* ---------------- SKILL-3 : PAGINATION ---------------- */

    public List<Product> getProductsWithPagination(int start, int size) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Product> q = session.createQuery("FROM Product", Product.class);
            q.setFirstResult(start);
            q.setMaxResults(size);
            return q.list();
        }
    }

    /* ---------------- SKILL-3 : AGGREGATES ---------------- */

    public long countAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT COUNT(p) FROM Product p", Long.class
            ).uniqueResult();
        }
    }

    public long countAvailableProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT COUNT(p) FROM Product p WHERE p.qty > 0", Long.class
            ).uniqueResult();
        }
    }

    public List<Object[]> countByDescription() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description",
                    Object[].class
            ).list();
        }
    }

    public Object[] getMinMaxPrice() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "SELECT MIN(p.price), MAX(p.price) FROM Product p",
                    Object[].class
            ).uniqueResult();
        }
    }

    /* ---------------- SKILL-3 : WHERE ---------------- */

    public List<Product> getProductsByPriceRange(double min, double max) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p WHERE p.price BETWEEN :min AND :max",
                    Product.class
            )
            .setParameter("min", min)
            .setParameter("max", max)
            .list();
        }
    }

    /* ---------------- SKILL-3 : LIKE ---------------- */

    public List<Product> nameStartsWith(String s) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p WHERE p.name LIKE :s",
                    Product.class
            ).setParameter("s", s + "%").list();
        }
    }

    public List<Product> nameEndsWith(String s) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p WHERE p.name LIKE :s",
                    Product.class
            ).setParameter("s", "%" + s).list();
        }
    }

    public List<Product> nameContains(String s) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p WHERE p.name LIKE :s",
                    Product.class
            ).setParameter("s", "%" + s + "%").list();
        }
    }

    public List<Product> nameWithExactLength(int len) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Product p WHERE LENGTH(p.name) = :len",
                    Product.class
            ).setParameter("len", len).list();
        }
    }
}
