/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.*;
import java.util.List;
import model.Venue;

/**
 *
 * @author habiy
 */
public interface VenueService extends Remote{
    boolean createVenue(Venue vn) throws RemoteException;
    boolean updateVenue(Venue vn) throws RemoteException;
    boolean deleteVenue(int id) throws RemoteException;
    boolean modifyVenueTakenSeats(int id, int seats, String mode) throws RemoteException;
    List<Venue> getAllVenues() throws RemoteException;
    List<Venue> searchVenues(String key) throws RemoteException;
    Venue getVenue(int id) throws RemoteException;
}
