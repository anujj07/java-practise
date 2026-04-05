package practical10;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        SessionFactory factory = configuration.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        User user = new User("Rahul", "rahul@gmail.com", "Pune");
        session.save(user);

        transaction.commit();
        session.close();
        factory.close();

        System.out.println("User inserted successfully.");
    }
}
