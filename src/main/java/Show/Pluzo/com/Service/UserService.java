package Show.Pluzo.com.Service;


import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import Show.Pluzo.com.Entity.User;

public interface UserService {
    User saveUser(User user);
    User login(String email, String password);
    boolean userExists(String email);
    int countUsers();
    boolean adminExists();
    User getUserById(Long id);
    boolean deleteUserById(Long id);
    List<User> getAllUsers();
    Collection<? extends GrantedAuthority> getAuthorities();

    // OTP-related
    User findByEmail(String email);
    void updateOtp(String email, String otp);
    boolean verifyOtp(String email, String otp);
    void sendOtp(String email, String otp);

   
    // ✅ Password change support
    User findUserByEmail(String email); // safe for null checks
}
