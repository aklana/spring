package ru.Maria.Nau_Java.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import ru.Maria.Nau_Java.entity.Group;
import ru.Maria.Nau_Java.entity.Phone;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.repository.GroupRepository;
import ru.Maria.Nau_Java.repository.ContactRepository;
import ru.Maria.Nau_Java.repository.PhoneRepository;
import ru.Maria.Nau_Java.repository.UserRepository;
import ru.Maria.Nau_Java.service.ContactPhoneService;

import java.util.List;
import java.util.UUID;

@SpringBootTest
@ActiveProfiles("test")
class ContactPhoneServiceTest {

    private final ContactPhoneService contactPhoneService;
    private final ContactRepository contactRepository;
    private final PhoneRepository phoneRepository;
    private final UserRepository userRepository;
    private final GroupRepository GroupRepository;

    @Autowired
    ContactPhoneServiceTest(ContactPhoneService contactPhoneService,
                            ContactRepository contactRepository,
                            PhoneRepository phoneRepository,
                            UserRepository userRepository,
                            GroupRepository GroupRepository) {
        this.contactPhoneService = contactPhoneService;
        this.contactRepository = contactRepository;
        this.phoneRepository = phoneRepository;
        this.userRepository = userRepository;
        this.GroupRepository = GroupRepository;
    }

    @Test
    void testCreateContactWithPhoneSuccess() {
        User user = new User();
        user.setLogin(UUID.randomUUID().toString());
        user.setEmail(UUID.randomUUID() + "@mail.com");
        user.setPassword("12345");
        userRepository.save(user);

        Group group = new Group();
        group.setName("study_" + UUID.randomUUID());
        group.setDescription("classmates");
        group.setColor("blue");
        group.setUser(user);
        GroupRepository.save(group);
        String firstName = "Masha_" + UUID.randomUUID();
        String lastName = "Chirkova_" + UUID.randomUUID();

        contactPhoneService.createContactWithPhone(
                firstName,
                lastName,
                "123456789",
                "mobile",
                true,
                user.getId(),
                group.getId()
        );

        Assertions.assertFalse(contactRepository.findByFirstNameAndLastName(firstName, lastName).isEmpty());
        List<Phone> phones = (List<Phone>) phoneRepository.findAll();
        Assertions.assertFalse(phones.isEmpty());
    }
}