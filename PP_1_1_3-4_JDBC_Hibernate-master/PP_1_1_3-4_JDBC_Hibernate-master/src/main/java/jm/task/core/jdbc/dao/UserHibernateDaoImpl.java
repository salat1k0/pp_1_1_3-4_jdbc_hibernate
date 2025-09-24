package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class UserHibernateDaoImpl implements UserDao{
    public UserHibernateDaoImpl(){}
    @Override
    public void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users("+
                "id BIGINT PRIMARY KEY AUTO_INCREMENT, "+
                "name VARCHAR(50), lastname VARCHAR(50), age TINYINT)";
        Transaction tx = null;
        try (Session session = Util.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            session.createSQLQuery(sql).executeUpdate();
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS users";
        Transaction tx = null;
        try (Session session = Util.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            session.createSQLQuery(sql).executeUpdate();
            tx.commit();
        } catch (Exception e){
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        Transaction tx = null;
        try (Session session = Util.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            session.save(new User(name, lastName,age));
            tx.commit();
        } catch (Exception e){
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public void removeUserById(long id) {
        Transaction tx = null;
        try (Session session = Util.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) session.delete(user);
            tx.commit();
        }catch (Exception e){
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public List<User> getAllUsers() {
        try (Session session = Util.getSessionFactory().openSession()) {
            Query<User> query = session.createQuery("from User", User.class);
            return query.getResultList();
        }
    }

    @Override
    public void cleanUsersTable() {
        Transaction tx = null;
        try (Session session = Util.getSessionFactory().openSession()){
            tx = session.beginTransaction();
            session.createQuery("delete from User").executeUpdate();
            tx.commit();
        }catch (Exception e){
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}
