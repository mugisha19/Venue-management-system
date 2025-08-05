/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.time.LocalDateTime;
/**
 *
 * @author habiy
 */
public class OtpVerification {

    private Long id;
    private String email;

    private String otp;

    private LocalDateTime expirationTime;

    private boolean verified = false;

    // Getters and Setters

    public OtpVerification() {
    }

    public OtpVerification(Long id) {
        this.id = id;
    }

    public OtpVerification(Long id, String email, String otp, LocalDateTime expirationTime) {
        this.id = id;
        this.email = email;
        this.otp = otp;
        this.expirationTime = expirationTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public LocalDateTime getExpirationTime() {
        return expirationTime;
    }

    public void setExpirationTime(LocalDateTime expirationTime) {
        this.expirationTime = expirationTime;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
    
    
}