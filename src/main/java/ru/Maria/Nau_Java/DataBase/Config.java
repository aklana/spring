package ru.Maria.Nau_Java.DataBase;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import ru.Maria.Nau_Java.entity.Contact;

@Configuration
public class Config {

    @Bean
    @Scope(value = BeanDefinition.SCOPE_SINGLETON)
    public List<Contact> contactContainer() {
        return new ArrayList<>();
    }
}