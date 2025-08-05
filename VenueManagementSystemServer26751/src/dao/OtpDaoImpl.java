package dao;

import model.OtpVerification;
import org.hibernate.Query;
import org.hibernate.Session;

import java.time.LocalDateTime;
import java.util.Optional;

public class OtpDaoImpl implements OtpDao {

    @Override
    public boolean saveOrUpdate(OtpVerification otp) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();
            session.beginTransaction();
            session.saveOrUpdate(otp);
            session.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    @Override
    public Optional<OtpVerification> findValidOtp(String email, String otp) {
        try (AutoCloseableSessionWrapper wrapper = AutoCloseableSessionWrapper.openSession()) {
            Session session = wrapper.getSession();

            String hql = "FROM OtpVerification WHERE email = :email AND otp = :otp AND expirationTime > :now AND verified = false";
            Query query = session.createQuery(hql);
            query.setParameter("email", email);
            query.setParameter("otp", otp);
            query.setParameter("now", LocalDateTime.now());

            OtpVerification result = (OtpVerification) query.uniqueResult();
            return Optional.ofNullable(result);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public boolean markAsVerified(OtpVerification otp) {
        otp.setVerified(true);
        return saveOrUpdate(otp);
    }
}
