package ru.Maria.Nau_Java.service;
import ru.Maria.Nau_Java.entity.Contact;
public interface Service {
    void createContact(int id, String name, String phone);
    Contact findById(int id);
    boolean deleteById(int id);
    boolean updatePhone(int id, String newPhone);
}
