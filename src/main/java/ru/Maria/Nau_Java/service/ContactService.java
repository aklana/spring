package ru.Maria.Nau_Java.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import ru.Maria.Nau_Java.DataBaseWork.CRUD;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.DataBaseWork.ContactCRUD;
import ru.Maria.Nau_Java.configuration.AppConfig;

@org.springframework.stereotype.Service
public class ContactService implements Service {

    private final CRUD<Contact, Integer> contactCRUD;
    private final AppConfig appConfig;

    @Autowired
    public ContactService(ContactCRUD contactCRUD, AppConfig appConfig) {
        this.contactCRUD = contactCRUD;
        this.appConfig = appConfig;
    }

    @PostConstruct
    public void init() {
        System.out.println("Application name: " + appConfig.getAppName());
        System.out.println("Application version: " + appConfig.getAppVersion());
    }

    @Override
    public void createContact(int id, String name, String phone) {
        Contact newContact = new Contact(id, name, phone);
        contactCRUD.create(newContact);
    }

    @Override
    public Contact findById(int id) {
        return contactCRUD.read(id);
    }

    @Override
    public boolean deleteById(int id) {
        Contact contact = contactCRUD.read(id);

        if (contact == null) {
            return false;
        }
        contactCRUD.delete(id);
        return true;
    }

    @Override
    public boolean updatePhone(int id, String phone) {
        Contact contact = contactCRUD.read(id);
        if (contact == null) {
            return false;
        }
        contact.setPhoneNumber(phone);
        contactCRUD.update(contact);
        return true;
    }
}
