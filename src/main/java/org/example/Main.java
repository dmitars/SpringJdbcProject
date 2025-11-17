package org.example;

import org.example.config.AppConfig;
import org.example.dao.AddressDao;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        var dao = context.getBean(AddressDao.class);
        System.out.println(dao.findAllByUserId(3));
        System.out.println(dao.findAllByUserId(5));

    }
}