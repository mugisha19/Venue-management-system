/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

import Dao.VenueDao;
import dao.AutoCloseableSessionWrapper;
import dao.HibernateUtil;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import model.Venue;
import service.VenueService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import model.Venue;
import java.util.List;
import java.util.ArrayList;
import java.rmi.RemoteException;
import model.VenueDTO;

/**
 *
 * @author habiy
 */
public class VenueServiceImpl extends UnicastRemoteObject implements VenueService{
    public VenueServiceImpl () throws RemoteException {
        
    }
    VenueDao dao = new VenueDao();
    @Override
    public boolean createVenue(Venue vn) throws RemoteException {
        return dao.createVenue(vn);
    }

    @Override
    public boolean updateVenue(Venue vn) throws RemoteException {
        return dao.updateVenue(vn);
    }

    @Override
    public boolean deleteVenue(int id) throws RemoteException {
        return dao.deleteVenue(id);
    }

    @Override
    public boolean modifyVenueTakenSeats(int id, int seats, String mode) throws RemoteException {
        return dao.modifyVenueTakenSeats(id, seats, mode);
    }

    @Override
    public List<Venue> getAllVenues() throws RemoteException {
       try {
            // Get the Hibernate collection
            VenueDao venues = new VenueDao();
            java.util.List hibernateList = venues.getAllVenues();
            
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
    public List<Venue> searchVenues(String key) throws RemoteException {
        return dao.searchVenues(key);
    }

    @Override
    public Venue getVenue(int id) throws RemoteException {
        return dao.getVenue(id);
    }
}
