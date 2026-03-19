package ru.Maria.Nau_Java.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.entity.Group;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.repository.GroupRepository;
import ru.Maria.Nau_Java.repository.ContactRepository;
import ru.Maria.Nau_Java.repository.UserRepository;

import java.util.List;
import java.util.UUID;

@SpringBootTest
@ActiveProfiles("test")
class ContactRepositoryCustomTest {

    private final ContactRepository contactRepository;
    private final UserRepository userRepository;
    private final GroupRepository GroupRepository;

    @Autowired
    public ContactRepositoryCustomTest(ContactRepository contactRepository,
                                       UserRepository userRepository,
                                       GroupRepository GroupRepository) {
        this.contactRepository = contactRepository;
        this.userRepository = userRepository;
        this.GroupRepository = GroupRepository;
    }

    @Test
    void testFindByFirstNameAndLastNameCriteria() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        Group group = new Group();
        group.setName("study" + UUID.randomUUID());
        group.setDescription("classmates");
        group.setColor("blue");
        group.setUser(user);
        GroupRepository.save(group);

        String firstName = "Masha_" + UUID.randomUUID();
        String lastName = "Chirkova_" + UUID.randomUUID();

        Contact contact = new Contact();
        contact.setFirstName(firstName);
        contact.setLastName(lastName);
        contact.setUser(user);
        contact.setGroup(group);
        contactRepository.save(contact);

        List<Contact> foundContacts =
                contactRepository.findByFirstNameAndLastNameCriteria(firstName, lastName);

        Assertions.assertFalse(foundContacts.isEmpty());
        Contact foundContact = foundContacts.getFirst();
        Assertions.assertEquals(firstName, foundContact.getFirstName());
        Assertions.assertEquals(lastName, foundContact.getLastName());
    }

    @Test
    void testFindByGroupNameCriteria() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        String groupName = "study_" + UUID.randomUUID();

        Group group = new Group();
        group.setName(groupName);
        group.setDescription("classmates");
        group.setColor("red");
        group.setUser(user);
        GroupRepository.save(group);

        Contact contact = new Contact();
        contact.setFirstName("Masha");
        contact.setLastName("Chirkova");
        contact.setUser(user);
        contact.setGroup(group);
        contactRepository.save(contact);

        List<Contact> foundContacts = contactRepository.findByGroupNameCriteria(groupName);

        Assertions.assertFalse(foundContacts.isEmpty());
        Contact foundContact = foundContacts.getFirst();
        Assertions.assertEquals(groupName, foundContact.getGroup().getName());
    }
}