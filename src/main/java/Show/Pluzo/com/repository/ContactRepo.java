package Show.Pluzo.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Show.Pluzo.com.Entity.Contact;

@Repository
public interface ContactRepo extends JpaRepository<Contact, Long> {
}
