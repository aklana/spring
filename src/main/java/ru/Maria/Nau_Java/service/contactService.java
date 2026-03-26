package ru.Maria.Nau_Java.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.DataBaseWork.ContactCRUD;
import ru.Maria.Nau_Java.configuration.AppConfig;

@Service
public class contactService implements service{

    private final ContactCRUD contactCRUD;
    private final AppConfig appConfig;

    @Autowired
    public contactService(ContactCRUD _contactCRUD, AppConfig _appConfig) {
        this.contactCRUD = _contactCRUD;
        this.appConfig = _appConfig;
    }

    @PostConstruct
    public void init() {
        System.out.println("Application name: " + appConfig.getAppName());
        System.out.println("Application version: " + appConfig.getAppVersion());
    }

    @Override
    public void createContact(int id, String name, String phone) {
        Contact newContact = new Contact();
        //newContact.setId(id);
        //newContact.setName(name);
        //newContact.setPhoneNumber(phone);
        contactCRUD.create(newContact);
    }

    @Override
    public Contact findById(int id) {
        return contactCRUD.read(id);
    }

    @Override
    public void deleteById(int id) {
        contactCRUD.delete(id);
    }

    @Override
    public void updatePhone(int id, String name, String phone) {
        Contact contact = new Contact();
        //contact.setId(id);
        //contact.setName(name);
        //contact.setPhoneNumber(phone);
        contactCRUD.update(contact);
    }
}
