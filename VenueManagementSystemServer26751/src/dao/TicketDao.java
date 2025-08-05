package dao;

import model.Ticket;
import model.Venue;
import org.hibernate.Query;
import org.hibernate.Session;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {
    
    public TicketDao() {
    }
    
    public boolean createTicket(Ticket ticket) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            // Start transaction
            session.beginTransaction();
            
            // Save the ticket
            System.out.println("DAO: Creating ticket for " + ticket.getCustomerName() + 
                              " at venue " + ticket.getVenueId());
            session.save(ticket);
            
            // Commit transaction
            session.getTransaction().commit();
            System.out.println("DAO: Ticket created successfully with ID " + ticket.getId());
            return true;
        } catch (Exception ex) {
            System.err.println("DAO Error creating ticket: " + ex.getMessage());
            ex.printStackTrace();
        }
        return false;
    }
    
    public List<Ticket> getAllTickets(int venueId) {
        List<Ticket> tickets = new ArrayList<>();
        
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            // Query using the venueId field
            String hql = "FROM Ticket t WHERE t.venueId = :venueId";
            Query query = session.createQuery(hql);
            query.setParameter("venueId", venueId);
            
            System.out.println("DAO: Executing query: " + hql + " with venueId=" + venueId);
            tickets = query.list();
            System.out.println("DAO: Query returned " + tickets.size() + " tickets");
            
            // Detach all entities to avoid lazy loading issues
            for (Ticket ticket : tickets) {
                session.evict(ticket);
            }
        } catch (Exception ex) {
            System.err.println("DAO Error in getAllTickets: " + ex.getMessage());
            ex.printStackTrace();
        }
        return tickets;
    }
    
    public List<Ticket> getAllTickets() {
        List<Ticket> tickets = new ArrayList<>();
        
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            // Simple query to get all tickets
            String hql = "FROM Ticket";
            Query query = session.createQuery(hql);
            
            System.out.println("DAO: Executing query to get all tickets");
            tickets = query.list();
            System.out.println("DAO: Query returned " + tickets.size() + " tickets");
            
            // Detach all entities to avoid lazy loading issues
            for (Ticket ticket : tickets) {
                session.evict(ticket);
            }
        } catch (Exception ex) {
            System.err.println("DAO Error in getAllTickets: " + ex.getMessage());
            ex.printStackTrace();
        }
        return tickets;
    }
    
    public Ticket getTicket(int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            Ticket ticket = (Ticket) session.get(Ticket.class, id);
            if (ticket != null) {
                // Detach to avoid lazy loading issues
                session.evict(ticket);
                System.out.println("DAO: Retrieved ticket with ID " + id);
            } else {
                System.out.println("DAO: No ticket found with ID " + id);
            }
            return ticket;
        } catch (Exception ex) {
            System.err.println("DAO Error in getTicket: " + ex.getMessage());
            ex.printStackTrace();
        }
        return null;
    }
    
    public boolean updateTicket(Ticket ticket) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            session.beginTransaction();
            session.update(ticket);
            session.getTransaction().commit();
            
            System.out.println("DAO: Updated ticket with ID " + ticket.getId());
            return true;
        } catch (Exception ex) {
            System.err.println("DAO Error updating ticket: " + ex.getMessage());
            ex.printStackTrace();
        }
        return false;
    }
    
    public boolean deleteTicket(int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Ticket ticket = (Ticket) session.get(Ticket.class, id);
            
            if (ticket != null) {
                session.beginTransaction();
                session.delete(ticket);
                session.getTransaction().commit();
                
                System.out.println("DAO: Deleted ticket with ID " + id);
                return true;
            } else {
                System.out.println("DAO: No ticket found to delete with ID " + id);
            }
        } catch (Exception ex) {
            System.err.println("DAO Error deleting ticket: " + ex.getMessage());
            ex.printStackTrace();
        }
        return false;
    }
    
    public int countTicketsForVenue(int venueId) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            
            String hql = "SELECT COUNT(t) FROM Ticket t WHERE t.venueId = :venueId";
            Query query = session.createQuery(hql);
            query.setParameter("venueId", venueId);
            
            Long count = (Long) query.uniqueResult();
            System.out.println("DAO: Counted " + count + " tickets for venue ID " + venueId);
            return count.intValue();
        } catch (Exception ex) {
            System.err.println("DAO Error counting tickets: " + ex.getMessage());
            ex.printStackTrace();
        }
        return 0;
    }
}