import org.hibernate.*;

import java.math.BigDecimal;
import java.sql.SQLException;

public class Main {
    private static final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    public static void main(String[] args) {
        createProduct("Laptop", new BigDecimal("800"));
        for (TransactionIsolationLevel level : TransactionIsolationLevel.values()){
            testIsolationLevel(level);
        }
        HibernateUtil.shutdown();
    }

    public static void createProduct(String username, BigDecimal price){
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Product product = new Product(username, price);
        session.persist(product);
        transaction.commit();
        session.close();
        System.out.println("Product "+product.getUsername()+" has been created!");
    }

    public static void testIsolationLevel(TransactionIsolationLevel level){
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.doWork(connection -> {
                try{
                    connection.setTransactionIsolation(level.getLevel());
                } catch (SQLException e){
                    e.printStackTrace();
                }
            });
            Product product = (Product) session.get(Product.class, 1L);
            System.out.println("\nIsolation Level: " +level);
            System.out.println("Current Price: " +product.getPrice());
            System.out.println("Waiting 5 seconds before update...");
            Thread.sleep(5000);
            product.setPrice(product.getPrice().add(new BigDecimal("100")));
            session.merge(product);
            transaction.commit();
            System.out.println("Product "+product.getUsername()+" has been updated to " + product.getPrice());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally{
            session.close();
        }
    }
}
