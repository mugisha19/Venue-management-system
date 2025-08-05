package dao;

import java.util.*;
import model.Staff;
import org.hibernate.*;
import org.mindrot.jbcrypt.BCrypt;

/**
 *
 * @author habiy
 */
public class StaffDao {
    public boolean createStaff(Staff sf) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            sf.setPassword(BCrypt.hashpw(sf.getPassword(), BCrypt.gensalt()));
            session.beginTransaction();
            session.save(sf);
            session.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public Staff login(String email, String pass) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Query query = session.createQuery("FROM Staff WHERE email = :email");
            query.setParameter("email", email);
            Staff sf = (Staff) query.uniqueResult();

            if (sf != null && BCrypt.checkpw(pass, sf.getPassword())) {
                return sf;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public boolean isEmailTaken(String email) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Query query = session.createQuery("FROM Staff WHERE email = :email");
            query.setParameter("email", email);
            return query.uniqueResult() != null;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public boolean isEmailTakenWhileUpdate(String email, int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Query query = session.createQuery("FROM Staff WHERE email = :email AND id <> :id");
            query.setParameter("email", email);
            query.setParameter("id", id);
            return query.uniqueResult() != null;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public Staff getStaff(Staff sf) {
    try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
        Session session = wrapper.getSession();
        System.out.println("getStaff called with ID: " + sf.getId());
        
        Query query = session.createQuery("FROM Staff WHERE id = :id");
        query.setParameter("id", sf.getId());
        Staff result = (Staff) query.uniqueResult();
        
        if (result == null) {
            System.out.println("No staff found with ID: " + sf.getId());
        } else {
            System.out.println("Found staff: " + result.getName() + " with ID: " + result.getId());
        }
        
        return result;
    } catch (Exception ex) {
        System.out.println("Exception in getStaff: " + ex.getMessage());
        ex.printStackTrace();
    }
    return null;
}
    public boolean updateStaffWithPasswordOption(int id, String name, String email, 
                                           String role, String password, boolean updatePassword) {
    try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
        Session session = wrapper.getSession();
        
        // Get existing staff directly with proper casting
        Staff staff = (Staff) session.get(Staff.class, id);
        if (staff == null) {
            System.out.println("updateStaffWithPasswordOption: Staff not found with ID: " + id);
            return false;
        }
        
        // Update fields
        staff.setName(name);
        staff.setEmail(email);
        staff.setRole(role);
        
        // Only update password if requested
        if (updatePassword) {
            staff.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
        }
        
        session.beginTransaction();
        session.update(staff);
        session.getTransaction().commit();
        return true;
    } catch (Exception ex) {
        System.out.println("Exception in updateStaffWithPasswordOption: " + ex.getMessage());
        ex.printStackTrace();
    }
    return false;
}
    public Staff getStaffById(int id) {
    try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
        Session session = wrapper.getSession();
        System.out.println("getStaffById called with ID: " + id);
        
        // Try direct get by ID with proper casting
        Staff staff = (Staff) session.get(Staff.class, id);
        
        if (staff == null) {
            System.out.println("No staff found with ID: " + id + " using session.get");
            
            // Fallback to HQL query
            Query query = session.createQuery("FROM Staff WHERE id = :id");
            query.setParameter("id", id);
            staff = (Staff) query.uniqueResult();
            
            if (staff == null) {
                System.out.println("No staff found with ID: " + id + " using HQL query");
            } else {
                System.out.println("Found staff with HQL: " + staff.getName());
            }
        } else {
            System.out.println("Found staff with session.get: " + staff.getName());
        }
        
        return staff;
    } catch (Exception ex) {
        System.out.println("Exception in getStaffById: " + ex.getMessage());
        ex.printStackTrace();
    }
    return null;
}

    @SuppressWarnings("unchecked")
    public List<Staff> getAllStaff() {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();

//            List<Staff> staffList = session.createQuery("select theStaff from Staff theStaff").list();
            List<Staff> staffList = session.createQuery("FROM Staff").list();

            return new ArrayList<>(staffList);
//            return staffList;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public boolean updateStaff(Staff sf) {
    try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
        Session session = wrapper.getSession();
        
        // Check if the password needs to be hashed
        // If it doesn't start with $2a$ or $2b$ (BCrypt format), hash it
        if (!sf.getPassword().startsWith("$2a$") && !sf.getPassword().startsWith("$2b$")) {
            sf.setPassword(BCrypt.hashpw(sf.getPassword(), BCrypt.gensalt()));
        }
        
        session.beginTransaction();
        session.update(sf);
        session.getTransaction().commit();
        return true;
    } catch (Exception ex) {
        ex.printStackTrace();
    }
    return false;
}

    public boolean deleteStaff(int id) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Staff sf = (Staff) session.get(Staff.class, id);
            if (sf != null) {
                session.beginTransaction();
                session.delete(sf);
                session.getTransaction().commit();
                return true;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    public List<Staff> searchStaff(String key) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            Query query = session.createQuery("FROM Staff WHERE name LIKE :key");
            query.setParameter("key", "%" + key + "%");
            return query.list();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }
}