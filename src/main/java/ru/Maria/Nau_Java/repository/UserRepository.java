package ru.Maria.Nau_Java.repository;

import org.springframework.data.repository.CrudRepository;
import ru.Maria.Nau_Java.entity.User;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource(path = "users")
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByLogin(String login);
}