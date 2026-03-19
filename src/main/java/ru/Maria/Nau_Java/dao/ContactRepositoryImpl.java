package ru.Maria.Nau_Java.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.entity.Group;

import java.util.List;

@Repository
public class ContactRepositoryImpl implements ContactRepositoryCustom {

    private final EntityManager entityManager;

    @Autowired
    public ContactRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Contact> findByFirstNameAndLastNameCriteria(String firstName, String lastName) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Contact> criteriaQuery = criteriaBuilder.createQuery(Contact.class);

        Root<Contact> contactRoot = criteriaQuery.from(Contact.class);

        Predicate firstNamePredicate = criteriaBuilder.equal(contactRoot.get("firstName"), firstName);
        Predicate lastNamePredicate = criteriaBuilder.equal(contactRoot.get("lastName"), lastName);

        criteriaQuery.select(contactRoot)
                .where(criteriaBuilder.and(firstNamePredicate, lastNamePredicate));

        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    @Override
    public List<Contact> findByGroupNameCriteria(String groupName) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Contact> criteriaQuery = criteriaBuilder.createQuery(Contact.class);

        Root<Contact> contactRoot = criteriaQuery.from(Contact.class);
        Join<Contact, Group> groupJoin = contactRoot.join("group", JoinType.INNER);

        Predicate groupNamePredicate = criteriaBuilder.equal(groupJoin.get("name"), groupName);

        criteriaQuery.select(contactRoot)
                .where(groupNamePredicate);

        return entityManager.createQuery(criteriaQuery).getResultList();
    }
}