package Show.Pluzo.com.Dao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Show.Pluzo.com.Entity.Contact;
import Show.Pluzo.com.Service.ContactService;
import Show.Pluzo.com.repository.ContactRepo;

@Service
public class ContactDao implements ContactService {

    @Autowired
    private ContactRepo contactRepo;

    @Override
    public Contact saveMessage(Contact contact) {
        return contactRepo.save(contact);
    }

    @Override
    public List<Contact> getAllMessages() {
        return contactRepo.findAll();
    }

    @Override
    public void deleteById(Long id) {
        contactRepo.deleteById(id);
    }
}
