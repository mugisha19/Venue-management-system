/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service.implementation;

/**
 *
 * @author habiy
 */
import dao.OtpDao;
import dao.OtpDaoImpl;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.time.LocalDateTime;
import java.util.Optional;
import model.OtpVerification;
import service.OtpService;

public class OtpServiceImpl extends UnicastRemoteObject implements OtpService {

    private final OtpDao otpDao = new OtpDaoImpl();

    public OtpServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public String generateOtp(String email) throws RemoteException {
        String otp = generateRandomOtp(6);
        LocalDateTime expiration = LocalDateTime.now().plusMinutes(5);

        OtpVerification otpEntity = new OtpVerification();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpirationTime(expiration);

        otpDao.saveOrUpdate(otpEntity);

        // TODO: Send OTP via email or SMS

        return otp; // or return "OTP sent" if you want to hide it
    }

    @Override
    public boolean verifyOtp(String email, String otp) throws RemoteException {
    Optional<OtpVerification> result = otpDao.findValidOtp(email, otp);
    if (result.isPresent()) {
        otpDao.markAsVerified(result.get());
        return true;
    }
    return false;
    }

    private String generateRandomOtp(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((int) (Math.random() * 10));
        }
        return sb.toString();
    }
}
