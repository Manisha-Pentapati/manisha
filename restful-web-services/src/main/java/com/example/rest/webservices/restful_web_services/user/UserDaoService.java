package com.example.rest.webservices.restful_web_services.user;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Component
public class UserDaoService {
    private static List<user> users=new ArrayList<>();
    static {
        users.add(new user(1,"manisha", LocalDate.now().minusYears(24)));
        users.add(new user(2,"Hema", LocalDate.now().minusYears(23)));
        users.add(new user(3,"Sandhya", LocalDate.now().minusYears(25)));

    }
    public List<user> findAll()
    {
        return users;
    }

    public user findOne(int id)
    {
        Predicate<? super user> predicate=user->user.getId().equals(id);
        return users.stream().filter(predicate).findFirst().get();
    }
}
