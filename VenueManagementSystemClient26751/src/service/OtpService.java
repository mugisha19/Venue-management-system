/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

/**
 *
 * @author habiy
 */
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface OtpService extends Remote {
    String generateOtp(String email) throws RemoteException;
    boolean verifyOtp(String email, String otp) throws RemoteException;
}
