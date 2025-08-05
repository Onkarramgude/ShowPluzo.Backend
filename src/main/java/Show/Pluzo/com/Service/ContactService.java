package Show.Pluzo.com.Service;

import Show.Pluzo.com.Entity.Contact;
import java.util.List;

public interface ContactService {
    Contact saveMessage(Contact contact);
    List<Contact> getAllMessages();              // ✅ Instance method
    void deleteById(Long id);                    // ✅ Instance method
}
