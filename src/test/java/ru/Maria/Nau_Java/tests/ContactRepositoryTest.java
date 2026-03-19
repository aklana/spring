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
class ContactRepositoryTest {

    private final ContactRepository contactRepository;
    private final UserRepository userRepository;
    private final GroupRepository contactGroupRepository;

    @Autowired
    ContactRepositoryTest(ContactRepository contactRepository,
                          UserRepository userRepository,
                          GroupRepository contactGroupRepository) {
        this.contactRepository = contactRepository;
        this.userRepository = userRepository;
        this.contactGroupRepository = contactGroupRepository;
    }

    @Test
    void testFindByFirstNameAndLastName() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        Group group = new Group();
        group.setName("friends" + UUID.randomUUID());
        group.setDescription("besties");
        group.setColor("blue");
        group.setUser(user);
        contactGroupRepository.save(group);

        String firstName = "Masha_" + UUID.randomUUID();
        String lastName = "Chirkova_" + UUID.randomUUID();

        Contact contact = new Contact();
        contact.setFirstName(firstName);
        contact.setLastName(lastName);
        contact.setUser(user);
        contact.setGroup(group);
        contactRepository.save(contact);

        List<Contact> foundContacts =
                contactRepository.findByFirstNameAndLastName(firstName, lastName);

        Assertions.assertFalse(foundContacts.isEmpty());
        Contact foundContact = foundContacts.getFirst();
        Assertions.assertEquals(firstName, foundContact.getFirstName());
        Assertions.assertEquals(lastName, foundContact.getLastName());
    }

    @Test
    void testFindByGroupName() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        String groupName = "study_" + UUID.randomUUID();

        Group group = new Group();
        group.setName(groupName);
        group.setDescription("study group");
        group.setColor("red");
        group.setUser(user);
        contactGroupRepository.save(group);

        Contact contact = new Contact();
        contact.setFirstName("Masha");
        contact.setLastName("Chirkova");
        contact.setUser(user);
        contact.setGroup(group);
        contactRepository.save(contact);

        List<Contact> foundContacts = contactRepository.findByGroupName(groupName);

        Assertions.assertFalse(foundContacts.isEmpty());
        Assertions.assertEquals(groupName, foundContacts.getFirst().getGroup().getName());
    }
}