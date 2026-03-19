package ru.Maria.Nau_Java.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import ru.Maria.Nau_Java.entity.Group;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.repository.GroupRepository;
import ru.Maria.Nau_Java.repository.ContactRepository;
import ru.Maria.Nau_Java.repository.UserRepository;
import ru.Maria.Nau_Java.service.ContactPhoneService;

import java.util.UUID;

@SpringBootTest
@ActiveProfiles("test")
class ContactPhoneRollbackTest {

    private final ContactPhoneService contactPhoneService;
    private final ContactRepository contactRepository;
    private final UserRepository userRepository;
    private final GroupRepository GroupRepository;

    @Autowired
    ContactPhoneRollbackTest(ContactPhoneService contactPhoneService,
                             ContactRepository contactRepository,
                             UserRepository userRepository,
                             GroupRepository GroupRepository) {
        this.contactPhoneService = contactPhoneService;
        this.contactRepository = contactRepository;
        this.userRepository = userRepository;
        this.GroupRepository = GroupRepository;
    }

    @Test
    void testCreateContactWithPhoneRollback() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        Group group = new Group();
        group.setName("study" + UUID.randomUUID());
        group.setDescription("classmates");
        group.setColor("black");
        group.setUser(user);
        GroupRepository.save(group);
        String firstName = "Masha_" + UUID.randomUUID();
        String lastName = "Chirkova_" + UUID.randomUUID();

        Assertions.assertThrows(RuntimeException.class, () ->
                contactPhoneService.createContactWithPhone(
                        firstName,
                        lastName,
                        null,
                        "mobile",
                        true,
                        user.getId(),
                        group.getId()
                )
        );

        Assertions.assertTrue(
                contactRepository.findByFirstNameAndLastName(firstName, lastName).isEmpty()
        );
    }
}