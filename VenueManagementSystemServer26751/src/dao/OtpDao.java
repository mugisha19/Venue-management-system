/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

/**
 *
 * @author habiy
 */
import java.util.Optional;
import model.OtpVerification;

public interface OtpDao {
    boolean saveOrUpdate(OtpVerification otp);
    Optional<OtpVerification> findValidOtp(String email, String otp);
    boolean markAsVerified(OtpVerification otp);
}