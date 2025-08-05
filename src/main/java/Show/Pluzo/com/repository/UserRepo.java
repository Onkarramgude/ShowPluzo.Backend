package Show.Pluzo.com.repository;

import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Show.Pluzo.com.Entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    
    User findByEmail(String email);

    boolean existsByEmail(String email);

    User findByEmailAndPassword(String email, String password);

    boolean existsByRole(String role); // ✅ used for checking if any admin exists

    Optional<User> findByRole(String role);

    void save(ConditionMessage message);
    }
