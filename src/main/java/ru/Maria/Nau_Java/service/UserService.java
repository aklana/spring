package ru.Maria.Nau_Java.service;

import ru.Maria.Nau_Java.entity.Role;
import ru.Maria.Nau_Java.entity.User;

public interface UserService {
    User addUser(String login, String password);
    User getUserByLogin(String login);
}