package ru.Maria.Nau_Java.service;

import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.entity.Group;
import ru.Maria.Nau_Java.entity.Phone;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.repository.GroupRepository;
import ru.Maria.Nau_Java.repository.ContactRepository;
import ru.Maria.Nau_Java.repository.PhoneRepository;
import ru.Maria.Nau_Java.repository.UserRepository;

@Service
public class ContactPhoneServiceImpl implements ContactPhoneService {

    private final ContactRepository contactRepository;
    private final PhoneRepository phoneRepository;
    private final UserRepository userRepository;
    private final GroupRepository GroupRepository;

    public ContactPhoneServiceImpl(ContactRepository contactRepository,
                                   PhoneRepository phoneRepository,
                                   UserRepository userRepository,
                                   GroupRepository GroupRepository) {
        this.contactRepository = contactRepository;
        this.phoneRepository = phoneRepository;
        this.userRepository = userRepository;
        this.GroupRepository = GroupRepository;
    }

    @Override
    @Transactional
    public void createContactWithPhone(String firstName,
                                       String lastName,
                                       String phoneNumber,
                                       String phoneType,
                                       Boolean isPrimary,
                                       Long userId,
                                       Long groupId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Group group = GroupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        if (phoneNumber == null) {
            throw new RuntimeException("Phone number cannot be null");
        }

        Contact contact = new Contact();
        contact.setFirstName(firstName);
        contact.setLastName(lastName);
        contact.setUser(user);
        contact.setGroup(group);

        Contact savedContact = contactRepository.save(contact);


        Phone phone = new Phone();
        phone.setNumber(phoneNumber);
        phone.setType(phoneType);
        phone.setIsPrimary(isPrimary);
        phone.setContact(savedContact);

        phoneRepository.save(phone);

    }
}