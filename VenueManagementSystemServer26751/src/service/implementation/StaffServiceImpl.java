/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import dao.AutoCloseableSessionWrapper;
import dao.StaffDao;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Staff;
import service.StaffService;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import org.hibernate.Session;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Implementation of the StaffService remote interface
 */
public class StaffServiceImpl extends UnicastRemoteObject implements StaffService {
    
    private final StaffDao staffDao;
    
    public StaffServiceImpl() throws RemoteException {
        super();
        staffDao = new StaffDao();
    }
    
    @Override
    public Staff createStaff(Staff staff) throws RemoteException {
        boolean success = staffDao.createStaff(staff);
        if (success) {
            return staff;
        }
        return null;
    }
    
    @Override
    public Staff login(String email, String password) throws RemoteException {
        return staffDao.login(email, password);
    }
    
    @Override
    public boolean isEmailTaken(String email) throws RemoteException {
        return staffDao.isEmailTaken(email);
    }
    
    @Override
    public boolean isEmailTakenWhileUpdate(String email, int id) throws RemoteException {
        return staffDao.isEmailTakenWhileUpdate(email, id);
    }
    
    @Override
    public Staff getStaff(Staff staff) throws RemoteException {
        return staffDao.getStaff(staff);
    }
    
    @Override
    public List<Staff> getAllStaff() throws RemoteException {
        try {
            // Get the Hibernate collection
            java.util.List hibernateList = staffDao.getAllStaff();
            
//            // Convert to plain ArrayList to avoid serialization issues
//            java.util.ArrayList plainList = new java.util.ArrayList();
//            
//            if (hibernateList != null) {
//                // Add each staff object to the plain list
//                for (Object obj : hibernateList) {
//                    Staff staff = (Staff) obj;
//                    plainList.add(staff);
//                }
//            }
//            
//            return plainList;

        return hibernateList;
        } catch (Exception e) {
            System.err.println("Error in getAllStaff: " + e.getMessage());
            e.printStackTrace();
            throw new RemoteException("Failed to get staff list", e);
        }
    }
    
    @Override
    public boolean updateStaff(Staff staff) throws RemoteException {
        return staffDao.updateStaff(staff);
    }
    
    @Override
    public boolean deleteStaff(int id) throws RemoteException {
        return staffDao.deleteStaff(id);
    }
    
    @Override
    public java.util.ArrayList searchStaff(String key) throws RemoteException {
        try {
            // Get the Hibernate collection
            java.util.List hibernateList = staffDao.searchStaff(key);
            
            // Convert to plain ArrayList to avoid serialization issues
            java.util.ArrayList plainList = new java.util.ArrayList();
            
            if (hibernateList != null) {
                // Add each staff object to the plain list
                for (Object obj : hibernateList) {
                    Staff staff = (Staff) obj;
                    plainList.add(staff);
                }
            }
            
            return plainList;
        } catch (Exception e) {
            System.err.println("Error in searchStaff: " + e.getMessage());
            e.printStackTrace();
            throw new RemoteException("Failed to search staff", e);
        }
    }
    @Override
    public Staff authenticateStaff(String email, String password) throws RemoteException {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();

            // First, retrieve the staff by email
            String hql = "FROM Staff WHERE email = :email";
            Staff staff = (Staff) session.createQuery(hql)
                                   .setParameter("email", email)
                                   .uniqueResult();

            // If staff exists and password matches
            if (staff != null && BCrypt.checkpw(password, staff.getPassword())) {
                return staff;
            }

            return null;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RemoteException("Authentication error: " + e.getMessage(), e);
        }
    }
    @Override
    public boolean updateStaffWithPasswordOption(int id, String name, String email, 
                                               String role, String password, boolean updatePassword) 
                                               throws RemoteException {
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
    
    private Map<String, OTPEntry> otpStore = new ConcurrentHashMap<>();

    private static class OTPEntry {
        String otp;
        long expiryTime;

        OTPEntry(String otp, long expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
        }
    }

    private static final long OTP_VALIDITY_MS = 5 * 60 * 1000; // 5 minutes

    @Override
    public boolean sendOTP(String email) throws RemoteException {
        String otp = "2000";  // fixed OTP

        long expiry = System.currentTimeMillis() + OTP_VALIDITY_MS;
        otpStore.put(email, new OTPEntry(otp, expiry));

        System.out.println("Temporary OTP for " + email + " is set to: " + otp);

        // TODO: Send OTP via email if needed

        return true;
    }

    @Override
    public boolean verifyOTP(String email, String otp) throws RemoteException {
        OTPEntry entry = otpStore.get(email);
        if (entry == null) return false;

        if (System.currentTimeMillis() > entry.expiryTime) {
            otpStore.remove(email);
            return false;
        }

        boolean result = entry.otp.equals(otp);
        if (result) {
            otpStore.remove(email);
        }
        return result;
    }


}