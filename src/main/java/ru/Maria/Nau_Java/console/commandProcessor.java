package ru.Maria.Nau_Java.console;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.service.contactService;

@Component
public class commandProcessor {

    private final contactService contactService;

    @Autowired
    public commandProcessor(contactService _contactService) {
        this.contactService = _contactService;
    }

    public void processCommand(String input) {

        String[] cmd = input.split(" ");

        switch (cmd[0]) {

            case "create" -> {
                int id = Integer.parseInt(cmd[1]);
                String name = cmd[2];
                String phone = cmd[3];

                contactService.createContact(id, name, phone);
                System.out.println("Контакт успешно создан");
            }

            case "read" -> {
                int id = Integer.parseInt(cmd[1]);
                Contact contact = contactService.findById(id);

                if (contact != null) {
                    //    System.out.println("Контакт: " + contact.getName() + " " + contact.getPhoneNumber());
                } else {
                    System.out.println("Контакт не найден");
                }
            }

            case "delete" -> {
                int id = Integer.parseInt(cmd[1]);
                contactService.deleteById(id);
                System.out.println("Контакт удален");
            }

            case "update" -> {
                int id = Integer.parseInt(cmd[1]);
                String name = cmd[2];
                String phoneNumber = cmd[3];

                contactService.updatePhone(id, name, phoneNumber);
                System.out.println("Телефон обновлен");
            }

            default -> System.out.println("Неизвестная команда");
        }
    }
}
