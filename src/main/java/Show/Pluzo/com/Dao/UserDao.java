package Show.Pluzo.com.Dao;

import Show.Pluzo.com.Entity.User;
import Show.Pluzo.com.Service.UserService;
import Show.Pluzo.com.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;

@Service
public class UserDao implements UserService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public User saveUser(User user) {
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }
        return userRepo.save(user);
    }

    @Override
    public boolean userExists(String email) {
        return userRepo.existsByEmail(email);
    }

    @Override
    public User login(String email, String password) {
        return userRepo.findByEmailAndPassword(email, password);
    }

    @Override
    public int countUsers() {
        return (int) userRepo.count();
    }

    @Override
    public boolean adminExists() {
        return userRepo.existsByRole("ADMIN");
    }

    @Override
    public User getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public boolean deleteUserById(Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepo.findAll(); 
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User findByEmail(String email) {
	    return userRepo.findByEmail(email);
	}

	@Override
	public void updateOtp(String email, String otp) {
	    User user = userRepo.findByEmail(email);
	    if (user != null) {
	        user.setOtp(otp);
	        userRepo.save(user);
	    }
	}

	@Override
	public boolean verifyOtp(String email, String otp) {
	    User user = userRepo.findByEmail(email);
	    if (user != null && otp.equals(user.getOtp())) {
	        user.setOtp(null);
	        userRepo.save(user);
	        return true;
	    }
	    return false;
	}

	@Override
	public void sendOtp(String email, String otp) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public User findUserByEmail(String email) {
	    return userRepo.findByEmail(email);
	}
}
