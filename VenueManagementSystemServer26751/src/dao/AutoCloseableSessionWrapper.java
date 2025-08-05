/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import org.hibernate.Session;

/**
 *
 * @author habiy
 */
public class AutoCloseableSessionWrapper implements AutoCloseable {

     private final Session session;
    
    public AutoCloseableSessionWrapper(Session session) {
        this.session = session;
    }
    
    public Session getSession() {
        return session;
    }
    
    @Override
    public void close() {
        if (session != null && session.isOpen()) {
            session.close();
        }
    }
    
    /**
     * Helper method to create and get a new session from the factory
     */
    public static AutoCloseableSessionWrapper openSession() {
        return new AutoCloseableSessionWrapper(
            HibernateUtil.getSessionFactory().openSession());
    }
    
}
