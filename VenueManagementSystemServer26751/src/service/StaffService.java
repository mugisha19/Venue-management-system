/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import model.Staff;

/**
 *
 * @author habiy
 */
public interface StaffService extends Remote{
    Staff createStaff(Staff sf) throws RemoteException;
    Staff login(String email, String pass) throws RemoteException;
    boolean isEmailTaken(String email) throws RemoteException;
    boolean isEmailTakenWhileUpdate(String email, int id) throws RemoteException;
    Staff getStaff(Staff sf) throws RemoteException;
    List<Staff> getAllStaff() throws RemoteException;
    boolean updateStaff(Staff sf) throws RemoteException;
    boolean deleteStaff(int id) throws RemoteException;
    List<Staff> searchStaff(String key) throws RemoteException;
    
    public boolean updateStaffWithPasswordOption(int id, String name, String email, 
                                           String role, String password, boolean updatePassword) 
                                           throws RemoteException;
    public Staff authenticateStaff(String email, String password) throws RemoteException;
     // ADD THESE TWO METHODS FOR OTP
    boolean sendOTP(String email) throws RemoteException;
    boolean verifyOTP(String email, String otp) throws RemoteException;
}
