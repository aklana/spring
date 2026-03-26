package ru.Maria.Nau_Java.dao;

import ru.Maria.Nau_Java.entity.Contact;
import java.util.List;

public interface ContactRepositoryCustom {

    List<Contact> findByFirstNameAndLastNameCriteria(String firstName, String lastName);

    List<Contact> findByGroupNameCriteria(String groupName);
}