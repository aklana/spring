package ru.Maria.Nau_Java.console;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ru.Maria.Nau_Java.entity.Contact;
import ru.Maria.Nau_Java.service.ContactService;
import ru.Maria.Nau_Java.service.Service;

@Component
public class CommandProcessor {

    private final Service contactService;

    @Autowired
    public CommandProcessor(ContactService contactService) {
        this.contactService = contactService;
    }

    public void processCommand(String input) {

        String[] cmd = input.split(" ");

        if (cmd.length == 0) {
            System.out.println("Команда не введена");
            return;
        }

        switch (cmd[0]) {

            case "create" -> {
                if (cmd.length != 4) {
                    System.out.println("Неверный формат");
                    return;
                }
                int id;
                try {
                    id = Integer.parseInt(cmd[1]);
                } catch (NumberFormatException e) {
                    System.out.println("ID должен быть числом");
                    return;
                }
                String name = cmd[2];
                String phone = cmd[3];

                contactService.createContact(id, name, phone);
                System.out.println("Контакт успешно создан");
            }

            case "read" -> {
                if (cmd.length != 2) {
                    System.out.println("Неверный формат");
                    return;
                }
                int id;
                try {
                    id = Integer.parseInt(cmd[1]);
                } catch (NumberFormatException e) {
                    System.out.println("ID должен быть числом");
                    return;
                }
                Contact contact = contactService.findById(id);

                if (contact != null) {
                    System.out.println("Контакт: " + contact.getName() + " " + contact.getPhoneNumber());
                } else {
                    System.out.println("Контакт не найден");
                }
            }

            case "delete" -> {
                if (cmd.length != 2) {
                    System.out.println("Неверный формат");
                    return;
                }
                int id;
                try {
                    id = Integer.parseInt(cmd[1]);
                } catch (NumberFormatException e) {
                    System.out.println("ID должен быть числом");
                    return;
                }
                boolean deleted = contactService.deleteById(id);
                if (deleted) {
                    System.out.println("Контакт удален");
                } else {
                    System.out.println("Контакт не найден");
                }
            }

            case "update" -> {
                if (cmd.length != 2) {
                    System.out.println("Неверный формат");
                    return;
                }
                int id;
                try {
                    id = Integer.parseInt(cmd[1]);
                } catch (NumberFormatException e) {
                    System.out.println("ID должен быть числом");
                    return;
                }
                String phoneNumber = cmd[2];

                boolean updated = contactService.updatePhone(id, phoneNumber);
                if (updated) {
                    System.out.println("Телефон обновлен");
                } else {
                    System.out.println("Контакт не найден");
                }
            }

            default -> System.out.println("Неизвестная команда");
        }
    }
}
