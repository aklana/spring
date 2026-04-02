package ru.Maria.Nau_Java.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.repository.ContactRepository;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @GetMapping("/search/by-full-name")
    public List<Contact> findByFirstNameAndLastName(
            @RequestParam String firstName,
            @RequestParam String lastName) {
        return contactRepository.findByFirstNameAndLastNameCriteria(firstName, lastName);
    }

    @GetMapping("/search/by-group")
    public List<Contact> findByGroupName(@RequestParam String groupName) {
        return contactRepository.findByGroupNameCriteria(groupName);
    }
}