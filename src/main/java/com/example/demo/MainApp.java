package com.example.demo;

import com.example.loose.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    static void main(String[] args) {
        ApplicationContext context=
                new ClassPathXmlApplicationContext("applicationBeanContext.xml");
        GreetingService greetingService= (GreetingService) context.getBean("myBean");
        greetingService.sayHello();
        UserService userServiceEmail=
                (UserService) context.getBean("UserServiceEmail");
        userServiceEmail.notifyUser("Hello Jani");

        UserService userServiceSMS= (UserService) context.getBean("UserServiceSMS");

        userServiceSMS.notifyUser("Sms");


    }
}
