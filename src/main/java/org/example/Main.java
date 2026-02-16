package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.setProperty("java.library.path", "C:\\Windows\\System32");
//
//        Client c = new Client();
//        c.setId(1234);
//
//        ContactDetails cd = new ContactDetails();
//        cd.setName("chani");
//        cd.setPhone("0527119706");
//
//        c.setContactDetails(cd);
//
//        addClient(c);
//        System.out.println("השמירה של הלקוח הסתיימה בהצלחה!");
//
//        Client foundClient = findClientById(1234);
//
//        if (foundClient != null) {
//            System.out.println("הלקוח נמצא: " + foundClient.getContactDetails().getName());
//        } else {
//            System.out.println("לא נמצא לקוח עם ה‑ID הזה");
//        }

//        Book book1 = new Book();
//        book1.setId(1);
//        book1.setName("Harry Potter");
//        book1.setCategory(Category.HISTORY);
//        book1.set_year(new Date());
//
//        addItem(book1);
//        System.out.println("פריט נשמר בהצלחה!");


//        List<Item> allItems = getAllItems();
//        System.out.println("כל הפריטים בספריה:");
//        for (Item item : allItems) {
//            System.out.println(item.getName());
//        }
//
        Item foundItem = getItemByName("Harry Potter");
//        if (foundItem != null) {
//            System.out.println("נמצא פריט: " + foundItem.getName());
//        } else {
//            System.out.println("לא נמצא פריט עם השם הזה");
//        }

        Client foundClient = findClientById(1234);

        if (foundClient != null && foundItem != null) {
            Loan loan1 = new Loan();
            loan1.setId(1);
            loan1.setClient(foundClient);
            loan1.setItem(foundItem);
            loan1.setLoanDate(new Date());
            loan1.setReturnDate(null);

            addLoan(loan1);
            System.out.println("השאלה נשמרה בהצלחה!");
        }
    }

    private static void addLoan(Loan loan1) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session session = sf.openSession();

        Transaction trn = session.beginTransaction();

        try {
            session.persist(loan1);
            trn.commit();
        } catch (Exception e) {
            if (trn != null) trn.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }


    public static void addClient(Client client) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session session = sf.openSession();

        Transaction trn = session.beginTransaction();

        try {
            session.persist(client);
            trn.commit();
        } catch (Exception e) {
            if (trn != null) trn.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    public static void addItem(Book book) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        Session session = sf.openSession();

        Transaction trn = session.beginTransaction();

        try {
            session.persist(book);
            trn.commit();
        } catch (Exception e) {
            if (trn != null) trn.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    public static Client findClientById (int id) {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Client client = null;
        try {
            client = session.get(Client.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return client;
    }

    public static List<Item> getAllItems() {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        List<Item> items = new ArrayList<>();

        try {
            items = session.createQuery("from Item", Item.class).list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }

        return items;
    }
    public static Item getItemByName(String name) {
        SessionFactory sf = HibernateUtil.getSessionFactory();
        Session session = sf.openSession();
        Item item = null;

        try {
            item = session.createQuery("from Item where name = :name", Item.class)
                    .setParameter("name", name)
                    .uniqueResult(); // מחזיר פריט אחד או null
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }

        return item;
    }

}