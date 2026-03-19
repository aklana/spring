package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import ru.Maria.Nau_Java.entity.Address;

public interface AddressRepository extends CrudRepository<Address, Long> {
}