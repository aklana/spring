package ru.Maria.Nau_Java.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.dao.ContactRepositoryCustom;

@RepositoryRestResource(path = "contacts")
public interface ContactRepository extends CrudRepository<Contact, Long>, ContactRepositoryCustom {

    List<Contact> findByFirstNameAndLastName(String firstName, String lastName);

    @Query("FROM Contact c WHERE c.group.name = :groupName")
    List<Contact> findByGroupName(String groupName);
}