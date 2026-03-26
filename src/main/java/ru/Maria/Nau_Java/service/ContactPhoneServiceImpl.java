package ru.Maria.Nau_Java.service;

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
    private final PlatformTransactionManager transactionManager;

    public ContactPhoneServiceImpl(ContactRepository contactRepository,
                                   PhoneRepository phoneRepository,
                                   UserRepository userRepository,
                                   GroupRepository GroupRepository,
                                   PlatformTransactionManager transactionManager) {
        this.contactRepository = contactRepository;
        this.phoneRepository = phoneRepository;
        this.userRepository = userRepository;
        this.GroupRepository = GroupRepository;
        this.transactionManager = transactionManager;
    }

    @Override
    public void createContactWithPhone(String firstName,
                                       String lastName,
                                       String phoneNumber,
                                       String phoneType,
                                       Boolean isPrimary,
                                       Long userId,
                                       Long groupId) {

        TransactionStatus status =
                transactionManager.getTransaction(new DefaultTransactionDefinition());

        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Group group = GroupRepository.findById(groupId)
                    .orElseThrow(() -> new RuntimeException("Group not found"));

            Contact contact = new Contact();
            contact.setFirstName(firstName);
            contact.setLastName(lastName);
            contact.setUser(user);
            contact.setGroup(group);

            Contact savedContact = contactRepository.save(contact);

            if (phoneNumber == null) {
                throw new RuntimeException("Phone number cannot be null");
            }

            Phone phone = new Phone();
            phone.setNumber(phoneNumber);
            phone.setType(phoneType);
            phone.setIsPrimary(isPrimary);
            phone.setContact(savedContact);

            phoneRepository.save(phone);

            transactionManager.commit(status);
        } catch (DataAccessException ex) {
            transactionManager.rollback(status);
            throw ex;
        }
        catch (RuntimeException ex) {
            transactionManager.rollback(status);
            throw ex;
        }
    }
}