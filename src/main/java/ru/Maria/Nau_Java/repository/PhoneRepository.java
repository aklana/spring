package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import ru.Maria.Nau_Java.entity.Phone;

public interface PhoneRepository extends CrudRepository<Phone, Long> {
}