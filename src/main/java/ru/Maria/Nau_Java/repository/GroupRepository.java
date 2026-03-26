package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.Maria.Nau_Java.entity.Group;

@RepositoryRestResource(path = "groups")
public interface GroupRepository extends CrudRepository<Group, Long> {
}