package ru.Maria.Nau_Java.service;
import ru.Maria.Nau_Java.entity.Contact;
public interface service {
    void createContact(int id, String name, String phone);
    Contact findById(int id);
    void deleteById(int id);
    void updatePhone(int id, String name, String newPhone);
}
