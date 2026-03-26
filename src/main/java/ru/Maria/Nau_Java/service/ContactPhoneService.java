package ru.Maria.Nau_Java.service;

public interface ContactPhoneService {

    void createContactWithPhone(String firstName,
                                String lastName,
                                String phoneNumber,
                                String phoneType,
                                Boolean isPrimary,
                                Long userId,
                                Long groupId);
}