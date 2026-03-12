package ru.Maria.Nau_Java.DataBaseWork;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.Maria.Nau_Java.entity.Contact;

@Component
public class ContactCRUD implements CRUD<Contact, Integer> {

    private final List<Contact> contactContainer;

    @Autowired
    public ContactCRUD(List<Contact> contactContainer) {
        this.contactContainer = contactContainer;
    }

    @Override
    public void create(Contact contact) {
        contactContainer.add(contact);
    }

    @Override
    public Contact read(Integer id) {
        for (Contact contact : contactContainer) {
            if (contact.getId() == id) {
                return contact;
            }
        }
        return null;
    }

    @Override
    public void update(Contact contact) {
        int size = contactContainer.size();
        for (int i = 0; i < size; i++) {
            if (contactContainer.get(i).getId() == contact.getId()) {
                contactContainer.set(i, contact);
                return;
            }
        }
    }

    @Override
    public void delete(Integer id) {
        for (int i = 0; i < contactContainer.size(); i++) {
            if (contactContainer.get(i).getId() == id) {
                contactContainer.remove(i);
                return;
            }
        }
    }
}
