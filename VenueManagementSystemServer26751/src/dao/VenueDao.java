package Dao;

import model.Venue;
import dao.AutoCloseableSessionWrapper;
import org.hibernate.Query;
import org.hibernate.Session;
import java.util.*;

public class VenueDao {

    public VenueDao() {
    }

    public boolean createVenue(Venue vn) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            session.beginTransaction();
            session.save(vn);
            session.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean updateVenue(Venue vn) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            session.beginTransaction();
            session.update(vn);
            session.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean deleteVenue(int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Venue venue = (Venue) session.get(Venue.class, id);
            if (venue != null) {
                session.beginTransaction();
                session.delete(venue);
                session.getTransaction().commit();
                return true;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean modifyVenueTakenSeats(int id, int seats, String mode) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            session.beginTransaction();

            String hql = (mode.equalsIgnoreCase("increase"))
                ? "UPDATE Venue SET takenSeats = takenSeats + :seats WHERE id = :id"
                : "UPDATE Venue SET takenSeats = takenSeats - :seats WHERE id = :id";

            Query query = session.createQuery(hql);
            query.setParameter("seats", seats);
            query.setParameter("id", id);

            int updated = query.executeUpdate();
            session.getTransaction().commit();

            return updated > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public List<Venue> getAllVenues() {
        List<Venue> venues = new ArrayList<>();
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
        Session session = wrapper.getSession();
        String hql = "FROM Venue";
        Query query = session.createQuery("FROM Venue");
        List<Venue> result = query.list();

        for (Venue v : result) {
            // Convert internal collections to plain lists
            v.setTickets(new ArrayList<>(v.getTickets()));
            v.setStaffList(new ArrayList<>(v.getStaffList()));
        }

        venues = new ArrayList<>(result); // Still wrap the top-level list
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return venues;
    }

    public List<Venue> searchVenues(String key) {
        List<Venue> venues = new ArrayList<>();
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            String hql = "FROM Venue WHERE name LIKE :key";
            Query query = session.createQuery(hql);
            query.setParameter("key", "%" + key + "%");
            venues = query.list();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return venues;
    }

    public Venue getVenue(int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            return (Venue) session.get(Venue.class, id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}
