package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import ru.Maria.Nau_Java.entity.Group;

public interface GroupRepository extends CrudRepository<Group, Long> {
}